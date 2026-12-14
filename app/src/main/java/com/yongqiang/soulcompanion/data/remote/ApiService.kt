package com.yongqiang.soulcompanion.data.remote

import com.yongqiang.soulcompanion.data.remote.dto.ChatRequest
import com.yongqiang.soulcompanion.data.remote.dto.ChatResponse
import com.yongqiang.soulcompanion.data.remote.dto.HealthResponse
import com.yongqiang.soulcompanion.data.remote.dto.MemorySyncRequest
import com.yongqiang.soulcompanion.data.remote.dto.MemorySyncResponse
import kotlinx.coroutines.flow.Flow
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.POST
import retrofit2.http.Query

interface ApiService {
    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("v1/chat/completions")
    suspend fun chatCompletions(@Body request: ChatRequest): ChatResponse

    @Headers("Content-Type: application/json", "Accept: text/event-stream")
    @POST("v1/chat/completions")
    fun chatCompletionsStream(@Body request: ChatRequest): Flow<String>

    @Headers("Content-Type: application/json")
    @POST("v1/memory/sync")
    suspend fun syncMemories(@Body request: MemorySyncRequest): MemorySyncResponse

    @GET("v1/memory/sync")
    suspend fun downloadMemories(@Query("since") since: Long): MemorySyncRequest

    @GET("health")
    suspend fun healthCheck(): HealthResponse
}