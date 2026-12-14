package com.yongqiang.soulcompanion.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class HealthResponse(
    val status: String, // "ok", "degraded", "down"
    val version: String? = null,
    val timestamp: Long? = null,
    val details: Map<String, Any>? = null
)