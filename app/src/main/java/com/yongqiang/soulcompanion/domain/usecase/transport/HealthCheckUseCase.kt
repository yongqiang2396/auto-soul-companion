package com.yongqiang.soulcompanion.domain.usecase.transport

import com.yongqiang.soulcompanion.data.remote.TransportRepository
import com.yongqiang.soulcompanion.data.remote.dto.HealthResponse
import javax.inject.Inject

class HealthCheckUseCase @Inject constructor(
    private val transportRepository: TransportRepository
) {
    operator fun invoke(): HealthResponse? {
        return transportRepository.healthCheck()
    }

    fun observe(): kotlinx.coroutines.flow.Flow<HealthResponse?> {
        return kotlinx.coroutines.flow.flow {
            while (true) {
                val health = transportRepository.healthCheck()
                emit(health)
                kotlinx.coroutines.delay(30_000) // 30 seconds
            }
        }
    }
}