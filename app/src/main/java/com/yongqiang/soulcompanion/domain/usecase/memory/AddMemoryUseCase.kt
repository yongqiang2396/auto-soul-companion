package com.yongqiang.soulcompanion.domain.usecase.memory

import com.yongqiang.soulcompanion.data.repository.MemoryRepository
import com.yongqiang.soulcompanion.domain.model.Memory
import javax.inject.Inject

class AddMemoryUseCase @Inject constructor(
    private val memoryRepository: MemoryRepository
) {
    operator fun invoke(memory: Memory) = memoryRepository.add(memory)

    fun addAll(memories: List<Memory>) = memoryRepository.addAll(memories)

    fun createChat(content: String, metadata: Map<String, Any> = emptyMap()): Memory {
        val memory = Memory.createChat(content, metadata)
        memoryRepository.add(memory)
        return memory
    }

    fun createFact(content: String, importance: Float = 1.0f): Memory {
        val memory = Memory.createFact(content, importance)
        memoryRepository.add(memory)
        return memory
    }
}