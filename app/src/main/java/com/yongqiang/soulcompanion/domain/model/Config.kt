package com.yongqiang.soulcompanion.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class Config(
    val apiEndpoint: String = "https://api.example.com",
    val apiKey: String = "",
    val deviceId: String = "",
    val userId: String = "",
    val roleName: String = "Companion",
    val rolePersonality: String = "friendly",
    val roleLanguage: String = "zh-CN",
    val autoStart: Boolean = true,
    val foregroundService: Boolean = true,
    val wakeLock: Boolean = true,
    val checkInterval: Int = 30,
    val timeout: Int = 10,
    val retryCount: Int = 3,
    val useProxy: Boolean = false,
    val proxyUrl: String = "",
    val debugMode: Boolean = false,
    val logLevel: String = "INFO",
    val dataSync: Boolean = true,
    val backupEnabled: Boolean = true
) {
    fun copyWith(
        apiEndpoint: String? = null,
        apiKey: String? = null,
        deviceId: String? = null,
        userId: String? = null,
        roleName: String? = null,
        rolePersonality: String? = null,
        roleLanguage: String? = null,
        autoStart: Boolean? = null,
        foregroundService: Boolean? = null,
        wakeLock: Boolean? = null,
        checkInterval: Int? = null,
        timeout: Int? = null,
        retryCount: Int? = null,
        useProxy: Boolean? = null,
        proxyUrl: String? = null,
        debugMode: Boolean? = null,
        logLevel: String? = null,
        dataSync: Boolean? = null,
        backupEnabled: Boolean? = null
    ): Config = Config(
        apiEndpoint = apiEndpoint ?: this.apiEndpoint,
        apiKey = apiKey ?: this.apiKey,
        deviceId = deviceId ?: this.deviceId,
        userId = userId ?: this.userId,
        roleName = roleName ?: this.roleName,
        rolePersonality = rolePersonality ?: this.rolePersonality,
        roleLanguage = roleLanguage ?: this.roleLanguage,
        autoStart = autoStart ?: this.autoStart,
        foregroundService = foregroundService ?: this.foregroundService,
        wakeLock = wakeLock ?: this.wakeLock,
        checkInterval = checkInterval ?: this.checkInterval,
        timeout = timeout ?: this.timeout,
        retryCount = retryCount ?: this.retryCount,
        useProxy = useProxy ?: this.useProxy,
        proxyUrl = proxyUrl ?: this.proxyUrl,
        debugMode = debugMode ?: this.debugMode,
        logLevel = logLevel ?: this.logLevel,
        dataSync = dataSync ?: this.dataSync,
        backupEnabled = backupEnabled ?: this.backupEnabled
    )
}