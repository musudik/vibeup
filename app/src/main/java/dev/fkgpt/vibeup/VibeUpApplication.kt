package dev.fkgpt.vibeup

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class VibeUpApplication : Application() {
    override fun onCreate() {
        super.onCreate()
    }
}