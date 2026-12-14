package com.yongqiang.soulcompanion.domain.usecase.memory

import com.yongqiang.soulcompanion.data.repository.MemoryRepository
import com.yongqiang.soulcompanion.domain.model.Memory
import javax.inject.Inject

class GetMemoriesUseCase @Inject constructor(
    private val memoryRepository: MemoryRepository
) {
    operator fun invoke(limit: Int = 50): List<Memory> = memoryRepository.getRecent(limit)

    fun byType(type: String, limit: Int = 50): List<Memory> = memoryRepository.getByType(type, limit)

    fun observe(): kotlinx.coroutines.flow.Flow<List<Memory>> = memoryRepository.observeAll()

    fun stats(): MemoryRepository.MemoryStats = memoryRepository.getStats()
}