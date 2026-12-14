package com.yongqiang.soulcompanion.data.repository

import com.yongqiang.soulcompanion.data.local.dao.ConfigDao
import com.yongqiang.soulcompanion.data.local.entity.ConfigEntity
import com.yongqiang.soulcompanion.data.local.preferences.PreferencesRepository
import com.yongqiang.soulcompanion.domain.model.Config
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ConfigRepository @Inject constructor(
    private val configDao: ConfigDao,
    private val preferencesRepository: PreferencesRepository
) {
    suspend fun getConfig(): Config {
        return preferencesRepository.getConfig()
    }

    fun observeConfig(): Flow<Config> {
        return preferencesRepository.observeConfig().toFlow()
    }

    suspend fun saveConfig(config: Config) {
        preferencesRepository.saveConfig(config)
    }

    suspend fun updateApiKey(apiKey: String) {
        preferencesRepository.updateApiKey(apiKey)
    }
}