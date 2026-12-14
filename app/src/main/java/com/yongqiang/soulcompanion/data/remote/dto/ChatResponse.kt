package com.yongqiang.soulcompanion.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class ChatResponse(
    val id: String? = null,
    val object: String? = null,
    val created: Long? = null,
    val model: String? = null,
    val choices: List<Choice>,
    val usage: Usage? = null
) {
    @Serializable
    data class Choice(
        val index: Int,
        val message: Message,
        val finish_reason: String? = null
    )

    @Serializable
    data class Message(
        val role: String,
        val content: String
    )

    @Serializable
    data class Usage(
        val prompt_tokens: Int,
        val completion_tokens: Int,
        val total_tokens: Int
    )
}