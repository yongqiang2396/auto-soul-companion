package com.yongqiang.soulcompanion.di

import android.content.Context
import com.yongqiang.soulcompanion.data.local.AppDatabase
import com.yongqiang.soulcompanion.data.local.dao.ConfigDao
import com.yongqiang.soulcompanion.data.local.dao.MemoryDao
import com.yongqiang.soulcompanion.data.local.preferences.PreferencesRepository
import com.yongqiang.soulcompanion.data.remote.TransportRepository
import com.yongqiang.soulcompanion.data.repository.ConfigRepository
import com.yongqiang.soulcompanion.data.repository.MemoryRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase {
        return AppDatabase.getInstance(context)
    }

    @Provides
    @Singleton
    fun provideMemoryDao(database: AppDatabase): MemoryDao = database.memoryDao()

    @Provides
    @Singleton
    fun provideConfigDao(database: AppDatabase): ConfigDao = database.configDao()

    @Provides
    @Singleton
    fun provideMemoryRepository(dao: MemoryDao): MemoryRepository = MemoryRepository(dao)

    @Provides
    @Singleton
    fun providePreferencesRepository(@ApplicationContext context: Context): PreferencesRepository =
        PreferencesRepository(context)

    @Provides
    @Singleton
    fun provideConfigRepository(
        configDao: ConfigDao,
        prefsRepo: PreferencesRepository
    ): ConfigRepository = ConfigRepository(configDao, prefsRepo)

    @Provides
    @Singleton
    fun provideTransportRepository(): TransportRepository = TransportRepository()
}