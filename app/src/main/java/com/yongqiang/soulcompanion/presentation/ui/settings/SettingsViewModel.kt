package com.yongqiang.soulcompanion.presentation.ui.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yongqiang.soulcompanion.data.repository.ConfigRepository
import com.yongqiang.soulcompanion.domain.model.Config
import com.yongqiang.soulcompanion.domain.model.RoleProfile
import com.yongqiang.soulcompanion.domain.usecase.role.GetRoleProfileUseCase
import com.yongqiang.soulcompanion.domain.usecase.role.UpdateRoleProfileUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val configRepository: ConfigRepository,
    private val getRoleProfileUseCase: GetRoleProfileUseCase,
    private val updateRoleProfileUseCase: UpdateRoleProfileUseCase
) : ViewModel() {

    private val _config = MutableStateFlow<Config>(Config())
    val config: StateFlow<Config> = _config.asStateFlow()

    private val _roleProfile = MutableStateFlow<RoleProfile>(RoleProfile.getDefault())
    val roleProfile: StateFlow<RoleProfile> = _roleProfile.asStateFlow()

    private val _isSaving = MutableStateFlow<Boolean>(false)
    val isSaving: StateFlow<Boolean> = _isSaving.asStateFlow()

    private val _saveResult = MutableStateFlow<String?>()
    val saveResult: StateFlow<String?> = _saveResult.asStateFlow()

    init {
        loadConfig()
        loadRoleProfile()
    }

    private fun loadConfig() {
        viewModelScope.launch {
            try {
                val cfg = configRepository.getConfig()
                _config.value = cfg
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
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

    fun updateApiEndpoint(endpoint: String) {
        val current = _config.value
        _config.value = current.copyWith(apiEndpoint = endpoint)
    }

    fun updateApiKey(key: String) {
        val current = _config.value
        _config.value = current.copyWith(apiKey = key)
    }

    fun updateDeviceId(deviceId: String) {
        val current = _config.value
        _config.value = current.copyWith(deviceId = deviceId)
    }

    fun updateUserId(userId: String) {
        val current = _config.value
        _config.value = current.copyWith(userId = userId)
    }

    fun updateRoleName(name: String) {
        val current = _roleProfile.value
        _roleProfile.value = current.copy(name = name)
    }

    fun updatePersonality(personality: String) {
        val current = _roleProfile.value
        _roleProfile.value = current.copy(personality = personality)
    }

    fun updateLanguage(language: String) {
        val current = _roleProfile.value
        _roleProfile.value = current.copy(language = language)
    }

    fun updateAutoStart(autoStart: Boolean) {
        val current = _config.value
        _config.value = current.copyWith(autoStart = autoStart)
    }

    fun updateForegroundService(enabled: Boolean) {
        val current = _config.value
        _config.value = current.copyWith(foregroundService = enabled)
    }

    fun updateWakeLock(enabled: Boolean) {
        val current = _config.value
        _config.value = current.copyWith(wakeLock = enabled)
    }

    fun updateDataSync(enabled: Boolean) {
        val current = _config.value
        _config.value = current.copyWith(dataSync = enabled)
    }

    fun updateBackupEnabled(enabled: Boolean) {
        val current = _config.value
        _config.value = current.copyWith(backupEnabled = enabled)
    }

    fun save() {
        _isSaving.value = true
        _saveResult.value = null

        viewModelScope.launch {
            try {
                // Save config
                configRepository.saveConfig(_config.value)

                // Save role profile
                updateRoleProfileUseCase(_roleProfile.value)

                _saveResult.value = "保存成功"
            } catch (e: Exception) {
                e.printStackTrace()
                _saveResult.value = "保存失败: ${e.message}"
            } finally {
                _isSaving.value = false
            }
        }
    }

    fun resetToDefaults() {
        _config.value = Config()
        _roleProfile.value = RoleProfile.getDefault()
    }
}