package com.yongqiang.soulcompanion.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Delete
import com.yongqiang.soulcompanion.data.local.entity.MemoryEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MemoryDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(memory: MemoryEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(memories: List<MemoryEntity>)

    @Query("SELECT * FROM memories ORDER BY timestamp DESC LIMIT :limit")
    suspend fun getRecent(limit: Int): List<MemoryEntity>

    @Query("SELECT * FROM memories WHERE type = :type ORDER BY timestamp DESC LIMIT :limit")
    suspend fun getByType(type: String, limit: Int): List<MemoryEntity>

    @Query("SELECT * FROM memories WHERE content LIKE '%' || :query || '%' ORDER BY importance * timestamp DESC LIMIT :limit")
    suspend fun search(query: String, limit: Int): List<MemoryEntity>

    @Query("SELECT * FROM memories ORDER BY timestamp DESC")
    fun observeAll(): Flow<List<MemoryEntity>>

    @Query("DELETE FROM memories WHERE type = :type")
    suspend fun deleteByType(type: String): Int

    @Query("DELETE FROM memories")
    suspend fun deleteAll(): Int

    @Query("SELECT COUNT(*) FROM memories")
    suspend fun count(): Int

    @Query("SELECT COUNT(*) FROM memories WHERE type = :type")
    suspend fun countByType(type: String): Int

    @Query("SELECT MIN(timestamp) FROM memories")
    suspend fun getOldestTimestamp(): Long?

    @Query("SELECT MAX(timestamp) FROM memories")
    suspend fun getNewestTimestamp(): Long?
}