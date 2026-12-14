package com.yongqiang.soulcompanion.data.remote

import com.yongqiang.soulcompanion.data.remote.dto.ChatRequest
import com.yongqiang.soulcompanion.data.remote.dto.ChatResponse
import com.yongqiang.soulcompanion.data.remote.dto.HealthResponse
import com.yongqiang.soulcompanion.data.remote.dto.MemorySyncRequest
import com.yongqiang.soulcompanion.data.remote.dto.MemorySyncResponse
import com.yongqiang.soulcompanion.domain.model.Config
import kotlinx.coroutines.flow.Flow
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import java.util.concurrent.TimeUnit
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TransportRepository @Inject constructor() {

    private var retrofit: Retrofit? = null
    private var apiService: ApiService? = null
    private var currentConfig: Config? = null

    fun initialize(config: Config) {
        if (config == currentConfig && retrofit != null) return
        currentConfig = config
        buildRetrofit(config)
    }

    private fun buildRetrofit(config: Config) {
        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = if (config.debugMode) HttpLoggingInterceptor.Level.BODY else HttpLoggingInterceptor.Level.NONE
        }

        val client = OkHttpClient.Builder()
            .connectTimeout(config.timeout.toLong(), TimeUnit.SECONDS)
            .readTimeout(config.timeout.toLong(), TimeUnit.SECONDS)
            .writeTimeout(config.timeout.toLong(), TimeUnit.SECONDS)
            .retryOnConnectionFailure(true)
            .addInterceptor(loggingInterceptor)
            .addInterceptor { chain ->
                val original = chain.request()
                val builder = original.newBuilder()
                    .header("Authorization", "Bearer ${config.apiKey}")
                    .header("User-Agent", "SoulCompanion/1.0 (Android)")
                    .method(original.method, original.body)
                chain.proceed(builder.build())
            }
            .build()

        retrofit = Retrofit.Builder()
            .baseUrl(config.apiEndpoint.ifBlank { "https://api.example.com" }.let { if (it.endsWith("/")) it else "$it/" })
            .client(client)
            .addConverterFactory(MoshiConverterFactory.create())
            .build()

        apiService = retrofit?.create(ApiService::class.java)
    }

    suspend fun ask(prompt: String, systemPrompt: String): String? {
        val service = apiService ?: return null
        val request = ChatRequest(
            messages = listOf(
                ChatRequest.Message("system", systemPrompt),
                ChatRequest.Message("user", prompt)
            )
        )
        try {
            val response = service.chatCompletions(request)
            return response.choices.firstOrNull()?.message?.content
        } catch (e: Exception) {
            e.printStackTrace()
            return null
        }
    }

    fun askStream(prompt: String, systemPrompt: String): Flow<String>? {
        val service = apiService ?: return null
        val request = ChatRequest(
            messages = listOf(
                ChatRequest.Message("system", systemPrompt),
                ChatRequest.Message("user", prompt)
            ),
            stream = true
        )
        return service.chatCompletionsStream(request)
    }

    suspend fun uploadMemories(memories: List<MemorySyncRequest.MemoryItem>): Boolean {
        val service = apiService ?: return false
        val request = MemorySyncRequest(memories = memories, timestamp = System.currentTimeMillis())
        try {
            val response = service.syncMemories(request)
            return response.success
        } catch (e: Exception) {
            e.printStackTrace()
            return false
        }
    }

    suspend fun downloadMemories(since: Long): List<MemorySyncRequest.MemoryItem>? {
        val service = apiService ?: return null
        try {
            val response = service.downloadMemories(since)
            return response.memories
        } catch (e: Exception) {
            e.printStackTrace()
            return null
        }
    }

    suspend fun healthCheck(): HealthResponse? {
        val service = apiService ?: return null
        try {
            return service.healthCheck()
        } catch (e: Exception) {
            e.printStackTrace()
            return HealthResponse(status = "down", details = mapOf("error" to e.message))
        }
    }
}