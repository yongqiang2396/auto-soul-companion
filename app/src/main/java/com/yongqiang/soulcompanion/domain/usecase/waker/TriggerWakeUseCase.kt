package com.yongqiang.soulcompanion.domain.usecase.waker

import android.content.Context
import androidx.work.OneTimeWorkRequest
import androidx.work.WorkManager
import com.yongqiang.soulcompanion.service.WakeWorker
import javax.inject.Inject

class TriggerWakeUseCase @Inject constructor(
    private val context: Context
) {
    private val workManager = WorkManager.getInstance(context)

    operator fun invoke(name: String, payload: Map<String, Any> = emptyMap()) {
        val builder = OneTimeWorkRequest.Builder(WakeWorker::class.java)
            .setInputData(androidx.work.Data.Builder()
                .putString("schedule_name", name)
                .putString("trigger", "manual")
                .build()
            )

        payload.forEach { (key, value) ->
            when (value) {
                is String -> builder.setInputData(builder.build().inputData.toBuilder().putString(key, value).build())
                is Int -> builder.setInputData(builder.build().inputData.toBuilder().putInt(key, value).build())
                is Long -> builder.setInputData(builder.build().inputData.toBuilder().putLong(key, value).build())
                is Boolean -> builder.setInputData(builder.build().inputData.toBuilder().putBoolean(key, value).build()
                is Float -> builder.setInputData(builder.build().inputData.toBuilder().putFloat(key, value).build())
                is Double -> builder.setInputData(builder.build().inputData.toBuilder().putDouble(key, value).build())
            }
        }

        workManager.enqueue(builder.build())
    }

    fun triggerWithDelay(name: String, delayMillis: Long, payload: Map<String, Any> = emptyMap()) {
        val builder = OneTimeWorkRequest.Builder(WakeWorker::class.java)
            .setInitialDelay(delayMillis, java.util.concurrent.TimeUnit.MILLISECONDS)
            .setInputData(androidx.work.Data.Builder()
                .putString("schedule_name", name)
                .putString("trigger", "delayed")
                .build()
            )

        payload.forEach { (key, value) ->
            when (value) {
                is String -> builder.setInputData(builder.build().inputData.toBuilder().putString(key, value).build())
                is Int -> builder.setInputData(builder.build().inputData.toBuilder().putInt(key, value).build()
                is Long -> builder.setInputData(builder.build().inputData.toBuilder().putLong(key, value).build())
                is Boolean -> builder.setInputData(builder.build().inputData.toBuilder().putBoolean(key, value).build())
                is Float -> builder.setInputData(builder.build().inputData.toBuilder().putFloat(key, value).build())
                is Double -> builder.setInputData(builder.build().inputData.toBuilder().putDouble(key, value).build())
            }
        }

        workManager.enqueue(builder.build())
    }
}