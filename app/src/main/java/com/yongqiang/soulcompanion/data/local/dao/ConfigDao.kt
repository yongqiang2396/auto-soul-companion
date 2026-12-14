package com.yongqiang.soulcompanion.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Delete
import com.yongqiang.soulcompanion.data.local.entity.ConfigEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ConfigDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(config: ConfigEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(configs: List<ConfigEntity>)

    @Query("SELECT * FROM configs WHERE key = :key")
    suspend fun get(key: String): ConfigEntity?

    @Query("SELECT * FROM configs")
    fun observeAll(): Flow<List<ConfigEntity>>

    @Query("DELETE FROM configs WHERE key = :key")
    suspend fun delete(key: String): Int

    @Query("DELETE FROM configs")
    suspend fun deleteAll(): Int
}