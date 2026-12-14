package com.yongqiang.soulcompanion.presentation.ui.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yongqiang.soulcompanion.domain.model.ChatMessage
import com.yongqiang.soulcompanion.domain.model.RoleProfile
import com.yongqiang.soulcompanion.domain.usecase.brain.ThinkUseCase
import com.yongqiang.soulcompanion.domain.usecase.brain.ThinkResult
import com.yongqiang.soulcompanion.domain.usecase.role.GetRoleProfileUseCase
import com.yongqiang.soulcompanion.domain.usecase.transport.AskApiUseCase
import com.yongqiang.soulcompanion.domain.usecase.transport.HealthCheckUseCase
import com.yongqiang.soulcompanion.domain.usecase.transport.SyncMemoriesUseCase
import com.yongqiang.soulcompanion.util.Extensions.launchIO
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val thinkUseCase: ThinkUseCase,
    private val getRoleProfileUseCase: GetRoleProfileUseCase,
    private val askApiUseCase: AskApiUseCase,
    private val healthCheckUseCase: HealthCheckUseCase,
    private val syncMemoriesUseCase: SyncMemoriesUseCase
) : ViewModel() {

    // UI State
    private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val messages: StateFlow<List<ChatMessage>> = _messages.asStateFlow()

    private val _isLoading = MutableStateFlow<Boolean>(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _isTyping = MutableStateFlow<Boolean>(false)
    val isTyping: StateFlow<Boolean> = _isTyping.asStateFlow()

    private val _connectionStatus = MutableStateFlow<ConnectionStatus>(ConnectionStatus.Unknown)
    val connectionStatus: StateFlow<ConnectionStatus> = _connectionStatus.asStateFlow()

    private val _roleProfile = MutableStateFlow<RoleProfile>(RoleProfile.getDefault())
    val roleProfile: StateFlow<RoleProfile> = _roleProfile.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>()
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    // Channel for streaming responses
    private val responseChannel = Channel<String>()

    init {
        loadRoleProfile()
        checkHealth()
    }

    private fun loadRoleProfile() {
        viewModelScope.launch {
            try {
                val profile = getRoleProfileUseCase()
                _roleProfile.value = profile
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    private fun checkHealth() {
        viewModelScope.launch {
            while (true) {
                try {
                    val health = healthCheckUseCase()
                    _connectionStatus.value = if (health?.status == "ok") {
                        ConnectionStatus.Connected
                    } else {
                        ConnectionStatus.Disconnected
                    }
                } catch (e: Exception) {
                    _connectionStatus.value = ConnectionStatus.Disconnected
                }
                kotlinx.coroutines.delay(30_000)
            }
        }
    }

    fun sendMessage(text: String) {
        val trimmed = text.trim()
        if (trimmed.isEmpty() || _isLoading.value) return

        // Add user message
        val userMessage = ChatMessage.user(trimmed)
        _messages.value = _messages.value + userMessage

        // Start thinking
        _isLoading.value = true
        _isTyping.value = true
        _errorMessage.value = null

        viewModelScope.launch {
            try {
                val result = thinkUseCase(trimmed)

                // Simulate typing delay
                if (result.humanized != null) {
                    kotlinx.coroutines.delay(result.humanized!!.typingDelayMs)
                }

                // Add AI response
                val aiMessage = ChatMessage.assistant(result.response).copy(
                    metadata = mapOf("strategy" to result.strategy.name)
                )
                _messages.value = _messages.value + aiMessage

                _isLoading.value = false
                _isTyping.value = false

            } catch (e: Exception) {
                e.printStackTrace()
                _errorMessage.value = "发送失败: ${e.message}"
                _isLoading.value = false
                _isTyping.value = false

                // Add error message
                val errorMsg = ChatMessage.assistant("抱歉，出错了。请重试。").copy(
                    metadata = mapOf("error" to true)
                )
                _messages.value = _messages.value + errorMsg
            }
        }
    }

    fun retryLastMessage() {
        // Find last user message and resend
        val lastUserMessage = _messages.value.lastOrNull { it.isFromUser }
        if (lastUserMessage != null) {
            // Remove error message if exists
            _messages.value = _messages.value.filterNot { it.metadata["error"] == true }
            sendMessage(lastUserMessage.content)
        }
    }

    fun clearChat() {
        _messages.value = emptyList()
    }

    fun syncMemories() {
        viewModelScope.launch {
            try {
                syncMemoriesUseCase.upload()
                _errorMessage.value = "同步成功"
            } catch (e: Exception) {
                _errorMessage.value = "同步失败: ${e.message}"
            }
        }
    }

    enum class ConnectionStatus {
        Connected, Disconnected, Unknown
    }
}