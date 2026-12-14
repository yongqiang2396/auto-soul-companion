package com.yongqiang.soulcompanion.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class ChatRequest(
    val model: String = "default",
    val messages: List<Message>,
    val temperature: Float = 0.7f,
    val max_tokens: Int = 1000,
    val stream: Boolean = false
) {
    @Serializable
    data class Message(
        val role: String, // "system", "user", "assistant"
        val content: String
    )
}