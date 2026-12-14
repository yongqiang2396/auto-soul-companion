package com.yongqiang.soulcompanion.domain.usecase.transport

import com.yongqiang.soulcompanion.data.remote.TransportRepository
import com.yongqiang.soulcompanion.domain.model.Config
import javax.inject.Inject

class AskApiUseCase @Inject constructor(
    private val transportRepository: TransportRepository
) {
    operator fun invoke(prompt: String, systemPrompt: String): String? {
        return transportRepository.ask(prompt, systemPrompt)
    }

    fun invokeStream(prompt: String, systemPrompt: String): kotlinx.coroutines.flow.Flow<String>? {
        return transportRepository.askStream(prompt, systemPrompt)
    }

    fun initialize(config: Config) {
        transportRepository.initialize(config)
    }
}