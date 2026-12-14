package com.yongqiang.soulcompanion.domain.usecase.role

import com.yongqiang.soulcompanion.data.repository.ConfigRepository
import com.yongqiang.soulcompanion.domain.model.Config
import com.yongqiang.soulcompanion.domain.model.RoleProfile
import javax.inject.Inject

class UpdateRoleProfileUseCase @Inject constructor(
    private val configRepository: ConfigRepository
) {
    operator fun invoke(profile: RoleProfile) {
        val currentConfig = configRepository.getConfig()
        val newConfig = currentConfig.copyWith(
            roleName = profile.name,
            rolePersonality = profile.personality,
            roleLanguage = profile.language
        )
        configRepository.saveConfig(newConfig)
    }

    fun updateName(name: String) {
        val currentConfig = configRepository.getConfig()
        configRepository.saveConfig(currentConfig.copyWith(roleName = name))
    }

    fun updatePersonality(personality: String) {
        val currentConfig = configRepository.getConfig()
        configRepository.saveConfig(currentConfig.copyWith(rolePersonality = personality))
    }

    fun updateLanguage(language: String) {
        val currentConfig = configRepository.getConfig()
        configRepository.saveConfig(currentConfig.copyWith(roleLanguage = language))
    }
}