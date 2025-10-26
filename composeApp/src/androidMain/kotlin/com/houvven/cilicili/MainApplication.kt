package com.houvven.cilicili

import android.app.Application
import setupSettingsFactory

class MainApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        setupSettingsFactory(this)
    }
}