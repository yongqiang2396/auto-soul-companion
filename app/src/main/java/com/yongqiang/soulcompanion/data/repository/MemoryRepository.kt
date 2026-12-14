package com.yongqiang.soulcompanion.data.repository

import com.yongqiang.soulcompanion.data.local.dao.MemoryDao
import com.yongqiang.soulcompanion.data.local.entity.MemoryEntity
import com.yongqiang.soulcompanion.domain.model.Memory
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import kotlinx.serialization.json.Json
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MemoryRepository @Inject constructor(
    private val memoryDao: MemoryDao
) {
    private val json = Json { ignoreUnknownKeys = true }

    suspend fun add(memory: Memory) {
        val entity = toEntity(memory)
        memoryDao.insert(entity)
    }

    suspend fun addAll(memories: List<Memory>) {
        val entities = memories.map { toEntity(it) }
        memoryDao.insertAll(entities)
    }

    suspend fun getRecent(limit: Int = 50): List<Memory> {
        return memoryDao.getRecent(limit).map { toDomain(it) }
    }

    suspend fun getByType(type: String, limit: Int = 50): List<Memory> {
        return memoryDao.getByType(type, limit).map { toDomain(it) }
    }

    suspend fun search(query: String, limit: Int = 20): List<Memory> {
        return memoryDao.search(query, limit).map { toDomain(it) }
    }

    fun observeAll(): Flow<List<Memory>> {
        return memoryDao.observeAll().map { it.map { toDomain(it) } }
    }

    suspend fun clear(type: String? = null) {
        if (type != null) {
            memoryDao.deleteByType(type)
        } else {
            memoryDao.deleteAll()
        }
    }

    suspend fun getStats(): MemoryStats {
        val total = memoryDao.count().await()
        val chatCount = memoryDao.countByType(MemoryEntity.TYPE_CHAT).await()
        val eventCount = memoryDao.countByType(MemoryEntity.TYPE_EVENT).await()
        val factCount = memoryDao.countByType(MemoryEntity.TYPE_FACT).await()
        val preferenceCount = memoryDao.countByType(MemoryEntity.TYPE_PREFERENCE).await()
        val oldest = memoryDao.getOldestTimestamp().await() ?: 0L
        val newest = memoryDao.getNewestTimestamp().await() ?: 0L

        return MemoryStats(
            total = total,
            byType = mapOf(
                MemoryEntity.TYPE_CHAT to chatCount,
                MemoryEntity.TYPE_EVENT to eventCount,
                MemoryEntity.TYPE_FACT to factCount,
                MemoryEntity.TYPE_PREFERENCE to preferenceCount
            ),
            oldestTimestamp = oldest,
            newestTimestamp = newest
        )
    }

    private fun toEntity(memory: Memory): MemoryEntity {
        return MemoryEntity(
            id = memory.id,
            type = memory.type,
            content = memory.content,
            metadataJson = json.encodeToString(memory.metadata),
            timestamp = memory.timestamp,
            importance = memory.importance
        )
    }

    private fun toDomain(entity: MemoryEntity): Memory {
        val metadata = json.decodeFromString<Map<String, Any>>(entity.metadataJson) ?: emptyMap()
        return Memory(
            id = entity.id,
            type = entity.type,
            content = entity.content,
            metadata = metadata,
            timestamp = entity.timestamp,
            importance = entity.importance
        )
    }

    data class MemoryStats(
        val total: Int,
        val byType: Map<String, Int>,
        val oldestTimestamp: Long,
        val newestTimestamp: Long
    )
}