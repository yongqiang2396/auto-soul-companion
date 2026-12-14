package com.yongqiang.soulcompanion.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class MemorySyncRequest(
    val memories: List<MemoryItem>,
    val timestamp: Long
) {
    @Serializable
    data class MemoryItem(
        val id: String,
        val type: String,
        val content: String,
        val metadata: Map<String, Any>,
        val timestamp: Long,
        val importance: Float
    )
}

@Serializable
data class MemorySyncResponse(
    val success: Boolean,
    val syncedCount: Int,
    val message: String? = null
)