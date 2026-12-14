package com.yongqiang.soulcompanion.domain.usecase.waker

import android.content.Context
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequest
import androidx.work.WorkManager
import com.yongqiang.soulcompanion.service.WakeWorker
import java.util.concurrent.TimeUnit
import javax.inject.Inject

class ScheduleWakeUseCase @Inject constructor(
    private val context: Context
) {
    private val workManager = WorkManager.getInstance(context)

    operator fun invoke(
        name: String,
        intervalMinutes: Long = 30,
        flexMinutes: Long = 5
    ) {
        val workRequest = PeriodicWorkRequest.Builder(
            WakeWorker::class.java,
            intervalMinutes,
            TimeUnit.MINUTES,
            flexMinutes,
            TimeUnit.MINUTES
        )
            .setInputData(androidx.work.Data.Builder().putString("schedule_name", name).build())
            .build()

        workManager.enqueueUniquePeriodicWork(
            name,
            ExistingPeriodicWorkPolicy.REPLACE,
            workRequest
        )
    }

    fun scheduleDaily(name: String, hour: Int, minute: Int) {
        // For exact time scheduling, use AlarmManager + WorkManager combo
        // Simplified: use periodic with 24h interval
        val workRequest = PeriodicWorkRequest.Builder(
            WakeWorker::class.java,
            24,
            TimeUnit.HOURS
        )
            .setInputData(androidx.work.Data.Builder()
                .putString("schedule_name", name)
                .putInt("hour", hour)
                .putInt("minute", minute)
                .build()
            )
            .build()

        workManager.enqueueUniquePeriodicWork(
            name,
            ExistingPeriodicWorkPolicy.REPLACE,
            workRequest
        )
    }

    fun cancel(name: String) {
        workManager.cancelUniqueWork(name)
    }

    fun cancelAll() {
        workManager.cancelAllWork()
    }

    fun getStatus(name: String): kotlinx.coroutines.flow.Flow<androidx.work.WorkInfo?> {
        return workManager.getWorkInfoByIdLiveData(
            workManager.getWorkInfosForUniqueWork(name).value?.firstOrNull()?.id ?: ""
        ).asFlow()
    }
}