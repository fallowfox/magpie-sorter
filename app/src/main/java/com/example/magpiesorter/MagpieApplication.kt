package com.example.magpiesorter

import android.app.Application
import com.example.magpiesorter.data.AppContainer
import com.example.magpiesorter.data.DefaultAppContainer

class MagpieApplication : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer()
    }
}