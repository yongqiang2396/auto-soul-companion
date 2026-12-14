package com.yongqiang.soulcompanion.domain.usecase.humanizer

import com.yongqiang.soulcompanion.domain.model.RoleProfile
import com.yongqiang.soulcompanion.domain.util.Humanizer
import javax.inject.Inject

class HumanizeTextUseCase @Inject constructor() {
    operator fun invoke(
        text: String,
        profile: RoleProfile,
        emotion: String = "neutral"
    ): Humanizer.HumanizedResult {
        val humanizer = Humanizer()
        return humanizer.humanize(
            text = text,
            language = profile.language,
            emotion = emotion,
            typingSpeedCpm = 50,
            addFiller = true,
            maxChunkSize = 50
        )
    }

    fun formatWithPersonality(text: String, profile: RoleProfile): String {
        return profile.formatResponse(text)
    }

    fun getTypingDelay(text: String): Long {
        return Humanizer.getTypingIndicatorDuration(text)
    }
}