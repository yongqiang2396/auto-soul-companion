package com.yongqiang.soulcompanion.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class Memory(
    val id: String,
    val type: String, // "chat", "event", "fact", "preference"
    val content: String,
    val metadata: Map<String, Any> = emptyMap(),
    val timestamp: Long = System.currentTimeMillis(),
    val importance: Float = 1.0f
) {
    companion object {
        const val TYPE_CHAT = "chat"
        const val TYPE_EVENT = "event"
        const val TYPE_FACT = "fact"
        const val TYPE_PREFERENCE = "preference"

        fun createChat(content: String, metadata: Map<String, Any> = emptyMap()): Memory {
            return Memory(
                id = "${System.currentTimeMillis()}",
                type = TYPE_CHAT,
                content = content,
                metadata = metadata,
                importance = 1.0f
            )
        }

        fun createFact(content: String, importance: Float = 1.0f): Memory {
            return Memory(
                id = "${System.currentTimeMillis()}",
                type = TYPE_FACT,
                content = content,
                importance = importance
            )
        }
    }
}