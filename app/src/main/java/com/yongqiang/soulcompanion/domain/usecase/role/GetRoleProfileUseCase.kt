package com.yongqiang.soulcompanion.domain.usecase.role

import com.yongqiang.soulcompanion.data.repository.ConfigRepository
import com.yongqiang.soulcompanion.domain.model.Config
import com.yongqiang.soulcompanion.domain.model.RoleProfile
import javax.inject.Inject

class GetRoleProfileUseCase @Inject constructor(
    private val configRepository: ConfigRepository
) {
    operator fun invoke(): RoleProfile {
        val config = configRepository.getConfig()
        return RoleProfile(
            name = config.roleName,
            personality = config.rolePersonality,
            language = config.roleLanguage
        )
    }

    fun observe(): kotlinx.coroutines.flow.Flow<RoleProfile> = configRepository.observeConfig().map { config ->
        RoleProfile(
            name = config.roleName,
            personality = config.rolePersonality,
            language = config.roleLanguage
        )
    }
}