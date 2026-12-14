package com.yongqiang.soulcompanion.data.local.preferences

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.preferencesKey
import androidx.datastore.preferences.rxjava3.RxPreferenceDataStoreBuilder
import androidx.datastore.rxjava3.RxDataStore
import com.yongqiang.soulcompanion.domain.model.Config
import io.reactivex.rxjava3.core.Completable
import io.reactivex.rxjava3.core.Single
import kotlinx.serialization.json.Json

class PreferencesRepository @Inject constructor(
    @ApplicationContext context: Context
) {
    private val dataStore: RxDataStore<Preferences> = RxPreferenceDataStoreBuilder(context, "soul_companion_prefs").build()
    private val json = Json { ignoreUnknownKeys = true }

    // Keys
    private object Keys {
        val API_ENDPOINT = preferencesKey<String>("api_endpoint")
        val API_KEY = preferencesKey<String>("api_key")
        val DEVICE_ID = preferencesKey<String>("device_id")
        val USER_ID = preferencesKey<String>("user_id")
        val ROLE_NAME = preferencesKey<String>("role_name")
        val ROLE_PERSONALITY = preferencesKey<String>("role_personality")
        val ROLE_LANGUAGE = preferencesKey<String>("role_language")
        val AUTO_START = preferencesKey<Boolean>("auto_start")
        val FOREGROUND_SERVICE = preferencesKey<Boolean>("foreground_service")
        val WAKE_LOCK = preferencesKey<Boolean>("wake_lock")
        val CHECK_INTERVAL = preferencesKey<Int>("check_interval")
        val TIMEOUT = preferencesKey<Int>("timeout")
        val RETRY_COUNT = preferencesKey<Int>("retry_count")
        val USE_PROXY = preferencesKey<Boolean>("use_proxy")
        val PROXY_URL = preferencesKey<String>("proxy_url")
        val DEBUG_MODE = preferencesKey<Boolean>("debug_mode")
        val LOG_LEVEL = preferencesKey<String>("log_level")
        val DATA_SYNC = preferencesKey<Boolean>("data_sync")
        val BACKUP_ENABLED = preferencesKey<Boolean>("backup_enabled")
    }

    suspend fun getConfig(): Config {
        val prefs = dataStore.data.firstOrNull().blockingGet() ?: Preferences()
        return Config(
            apiEndpoint = prefs[Keys.API_ENDPOINT] ?: "https://api.example.com",
            apiKey = prefs[Keys.API_KEY] ?: "",
            deviceId = prefs[Keys.DEVICE_ID] ?: "",
            userId = prefs[Keys.USER_ID] ?: "",
            roleName = prefs[Keys.ROLE_NAME] ?: "Companion",
            rolePersonality = prefs[Keys.ROLE_PERSONALITY] ?: "friendly",
            roleLanguage = prefs[Keys.ROLE_LANGUAGE] ?: "zh-CN",
            autoStart = prefs[Keys.AUTO_START] ?: true,
            foregroundService = prefs[Keys.FOREGROUND_SERVICE] ?: true,
            wakeLock = prefs[Keys.WAKE_LOCK] ?: true,
            checkInterval = prefs[Keys.CHECK_INTERVAL] ?: 30,
            timeout = prefs[Keys.TIMEOUT] ?: 10,
            retryCount = prefs[Keys.RETRY_COUNT] ?: 3,
            useProxy = prefs[Keys.USE_PROXY] ?: false,
            proxyUrl = prefs[Keys.PROXY_URL] ?: "",
            debugMode = prefs[Keys.DEBUG_MODE] ?: false,
            logLevel = prefs[Keys.LOG_LEVEL] ?: "INFO",
            dataSync = prefs[Keys.DATA_SYNC] ?: true,
            backupEnabled = prefs[Keys.BACKUP_ENABLED] ?: true
        )
    }

    suspend fun saveConfig(config: Config): Completable {
        return dataStore.updateDataAsync { prefs ->
            prefs.toMutablePreferences().apply {
                put(Keys.API_ENDPOINT, config.apiEndpoint)
                put(Keys.API_KEY, config.apiKey)
                put(Keys.DEVICE_ID, config.deviceId)
                put(Keys.USER_ID, config.userId)
                put(Keys.ROLE_NAME, config.roleName)
                put(Keys.ROLE_PERSONALITY, config.rolePersonality)
                put(Keys.ROLE_LANGUAGE, config.roleLanguage)
                put(Keys.AUTO_START, config.autoStart)
                put(Keys.FOREGROUND_SERVICE, config.foregroundService)
                put(Keys.WAKE_LOCK, config.wakeLock)
                put(Keys.CHECK_INTERVAL, config.checkInterval)
                put(Keys.TIMEOUT, config.timeout)
                put(Keys.RETRY_COUNT, config.retryCount)
                put(Keys.USE_PROXY, config.useProxy)
                put(Keys.PROXY_URL, config.proxyUrl)
                put(Keys.DEBUG_MODE, config.debugMode)
                put(Keys.LOG_LEVEL, config.logLevel)
                put(Keys.DATA_SYNC, config.dataSync)
                put(Keys.BACKUP_ENABLED, config.backupEnabled)
            }.toPreferences()
        }
    }

    suspend fun updateApiKey(apiKey: String): Completable {
        return dataStore.updateDataAsync { prefs ->
            prefs.toMutablePreferences().apply {
                put(Keys.API_KEY, apiKey)
            }.toPreferences()
        }
    }

    suspend fun observeConfig(): Single<Config> = dataStore.data
        .map { prefs ->
            Config(
                apiEndpoint = prefs[Keys.API_ENDPOINT] ?: "https://api.example.com",
                apiKey = prefs[Keys.API_KEY] ?: "",
                deviceId = prefs[Keys.DEVICE_ID] ?: "",
                userId = prefs[Keys.USER_ID] ?: "",
                roleName = prefs[Keys.ROLE_NAME] ?: "Companion",
                rolePersonality = prefs[Keys.ROLE_PERSONALITY] ?: "friendly",
                roleLanguage = prefs[Keys.ROLE_LANGUAGE] ?: "zh-CN",
                autoStart = prefs[Keys.AUTO_START] ?: true,
                foregroundService = prefs[Keys.FOREGROUND_SERVICE] ?: true,
                wakeLock = prefs[Keys.WAKE_LOCK] ?: true,
                checkInterval = prefs[Keys.CHECK_INTERVAL] ?: 30,
                timeout = prefs[Keys.TIMEOUT] ?: 10,
                retryCount = prefs[Keys.RETRY_COUNT] ?: 3,
                useProxy = prefs[Keys.USE_PROXY] ?: false,
                proxyUrl = prefs[Keys.PROXY_URL] ?: "",
                debugMode = prefs[Keys.DEBUG_MODE] ?: false,
                logLevel = prefs[Keys.LOG_LEVEL] ?: "INFO",
                dataSync = prefs[Keys.DATA_SYNC] ?: true,
                backupEnabled = prefs[Keys.BACKUP_ENABLED] ?: true
            )
        }
        .firstOrError()
}