package com.yongqiang.soulcompanion.service

import android.content.Context
import android.util.Log
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.yongqiang.soulcompanion.domain.model.Config
import com.yongqiang.soulcompanion.domain.usecase.brain.ThinkUseCase
import com.yongqiang.soulcompanion.domain.usecase.transport.HealthCheckUseCase
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

@AndroidEntryPoint
class WakeWorker @Inject constructor(
    @Suppress("UNUSED_PARAMETER") context: Context,
    @Suppress("UNUSED_PARAMETER") params: WorkerParameters,
    private val thinkUseCase: ThinkUseCase,
    private val healthCheckUseCase: HealthCheckUseCase
) : CoroutineWorker(context, params) {

    companion object {
        const val TAG = "WakeWorker"
    }

    override suspend fun doWork(): Result {
        return try {
            val scheduleName = inputData.getString("schedule_name") ?: "default"
            val trigger = inputData.getString("trigger") ?: "periodic"

            when (trigger) {
                "periodic" -> doPeriodicWake(scheduleName)
                "manual" -> doManualWake(scheduleName)
                "delayed" -> doDelayedWake(scheduleName)
                else -> doPeriodicWake(scheduleName)
            }
            Result.success()
        } catch (e: Exception) {
            Log.e(TAG, "WakeWorker failed", e)
            Result.retry()
        }
    }

    private suspend fun doPeriodicWake(scheduleName: String) {
        Log.d(TAG, "Periodic wake: $scheduleName")

        // Health check
        val health = healthCheckUseCase()
        if (health?.status != "ok") {
            Log.w(TAG, "Health check failed: ${health?.status}")
        }

        // Could trigger proactive message generation here
        // For now, just log
        Log.d(TAG, "Wake cycle completed for $scheduleName")
    }

    private suspend fun doManualWake(scheduleName: String) {
        Log.d(TAG, "Manual wake triggered: $scheduleName")
        // Could generate a proactive message
    }

    private suspend fun doDelayedWake(scheduleName: String) {
        Log.d(TAG, "Delayed wake: $scheduleName")
    }
}