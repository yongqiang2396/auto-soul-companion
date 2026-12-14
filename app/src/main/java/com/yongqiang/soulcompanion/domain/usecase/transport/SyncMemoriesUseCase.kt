package com.yongqiang.soulcompanion.domain.usecase.transport

import com.yongqiang.soulcompanion.data.remote.TransportRepository
import com.yongqiang.soulcompanion.data.remote.dto.MemorySyncRequest
import com.yongqiang.soulcompanion.domain.model.Memory
import com.yongqiang.soulcompanion.domain.repository.MemoryRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.serialization.json.Json
import javax.inject.Inject

class SyncMemoriesUseCase @Inject constructor(
    private val transportRepository: TransportRepository,
    private val memoryRepository: MemoryRepository
) {
    private val json = Json { ignoreUnknownKeys = true }

    suspend fun upload(): Boolean {
        val memories = memoryRepository.getRecent(100)
        val items = memories.map { memory ->
            MemorySyncRequest.MemoryItem(
                id = memory.id,
                type = memory.type,
                content = memory.content,
                metadata = memory.metadata,
                timestamp = memory.timestamp,
                importance = memory.importance
            )
        }
        return transportRepository.uploadMemories(items)
    }

    suspend fun download(since: Long = 0): List<MemorySyncRequest.MemoryItem>? {
        return transportRepository.downloadMemories(since)
    }
}