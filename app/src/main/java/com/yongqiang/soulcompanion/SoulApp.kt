package com.yongqiang.soulcompanion

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class SoulApp : Application() {
    override fun onCreate() {
        super.onCreate()
        // Initialize any global configs here
    }
}