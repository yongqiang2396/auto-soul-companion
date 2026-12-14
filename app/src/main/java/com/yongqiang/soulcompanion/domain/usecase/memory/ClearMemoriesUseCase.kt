package com.yongqiang.soulcompanion.domain.usecase.memory

import com.yongqiang.soulcompanion.data.repository.MemoryRepository
import javax.inject.Inject

class ClearMemoriesUseCase @Inject constructor(
    private val memoryRepository: MemoryRepository
) {
    operator fun invoke(type: String? = null) = memoryRepository.clear(type)

    fun clearChat() = memoryRepository.clear(Memory.TYPE_CHAT)

    fun clearAll() = memoryRepository.clear()
}