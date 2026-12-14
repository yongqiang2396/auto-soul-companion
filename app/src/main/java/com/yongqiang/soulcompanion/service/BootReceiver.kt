package com.yongqiang.soulcompanion.service

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import androidx.work.WorkManager
import com.yongqiang.soulcompanion.domain.model.Config
import com.yongqiang.soulcompanion.domain.usecase.waker.ScheduleWakeUseCase
import com.yongqiang.soulcompanion.util.Constants
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class BootReceiver : BroadcastReceiver() {

    @Inject
    lateinit var scheduleWakeUseCase: ScheduleWakeUseCase

    @Inject
    lateinit var configRepository: com.yongqiang.soulcompanion.data.repository.ConfigRepository

    override fun onReceive(context: Context, intent: Intent) {
        val action = intent.action
        Log.d("BootReceiver", "Received action: $action")

        if (action == Intent.ACTION_BOOT_COMPLETED || action == Intent.ACTION_QUICKBOOT_POWERON) {
            // Use a coroutine scope to do async work
            // Since BroadcastReceiver runs on main thread, we need to be quick
            // Schedule the actual work via WorkManager
            scheduleWakeOnBoot(context)
        }
    }

    private fun scheduleWakeOnBoot(context: Context) {
        // Get config asynchronously and schedule if auto_start is enabled
        // We'll use a simple approach: schedule default wake work
        // The actual config check will happen in the worker

        val workManager = WorkManager.getInstance(context)

        // Check if we should auto-start by reading from preferences
        // For now, schedule the default periodic wake
        scheduleWakeUseCase(
            name = Constants.WORK_NAME_WAKE,
            intervalMinutes = 30
        )

        Log.d("BootReceiver", "Scheduled wake work on boot")
    }
}