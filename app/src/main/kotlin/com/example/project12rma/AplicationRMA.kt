package com.example.project12rma

import android.app.Application
import android.util.Log
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class AplicationRMA : Application() {
    override fun onCreate() {
        super.onCreate()
        Log.d("Test", "App: onCreate()")
    }
}