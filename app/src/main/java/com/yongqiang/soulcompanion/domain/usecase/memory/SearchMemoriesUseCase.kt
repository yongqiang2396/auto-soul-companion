package com.yongqiang.soulcompanion.domain.usecase.memory

import com.yongqiang.soulcompanion.data.repository.MemoryRepository
import com.yongqiang.soulcompanion.domain.model.Memory
import javax.inject.Inject

class SearchMemoriesUseCase @Inject constructor(
    private val memoryRepository: MemoryRepository
) {
    operator fun invoke(query: String, limit: Int = 20): List<Memory> = memoryRepository.search(query, limit)
}