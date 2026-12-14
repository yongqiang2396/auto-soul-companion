package com.yongqiang.soulcompanion.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class ChatMessage(
    val id: String = "${System.currentTimeMillis()}",
    val role: Role, // USER, ASSISTANT, SYSTEM
    val content: String,
    val timestamp: Long = System.currentTimeMillis(),
    val metadata: Map<String, Any> = emptyMap()
) {
    enum class Role {
        USER, ASSISTANT, SYSTEM
    }

    companion object {
        fun user(content: String): ChatMessage = ChatMessage(role = Role.USER, content = content)
        fun assistant(content: String): ChatMessage = ChatMessage(role = Role.ASSISTANT, content = content)
        fun system(content: String): ChatMessage = ChatMessage(role = Role.SYSTEM, content = content)
    }

    val isFromUser: Boolean get() = role == Role.USER
    val isFromAssistant: Boolean get() = role == Role.ASSISTANT
}