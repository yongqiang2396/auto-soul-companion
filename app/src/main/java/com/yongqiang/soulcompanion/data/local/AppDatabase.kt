package com.yongqiang.soulcompanion.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.yongqiang.soulcompanion.data.local.converter.Converters
import com.yongqiang.soulcompanion.data.local.dao.ConfigDao
import com.yongqiang.soulcompanion.data.local.dao.MemoryDao
import com.yongqiang.soulcompanion.data.local.entity.ConfigEntity
import com.yongqiang.soulcompanion.data.local.entity.MemoryEntity

@Database(
    entities = [MemoryEntity::class, ConfigEntity::class],
    version = 1,
    exportSchema = true
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun memoryDao(): MemoryDao
    abstract fun configDao(): ConfigDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "soul_companion.db"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}