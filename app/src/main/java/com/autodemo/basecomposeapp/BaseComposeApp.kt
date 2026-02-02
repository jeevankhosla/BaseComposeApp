package com.autodemo.basecomposeapp

import android.app.Application
import com.autodemo.basecomposeapp.core.network.InternetManager
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class BaseComposeApp : Application(){
    lateinit var internetManager: InternetManager
        private set

    override fun onCreate() {
        super.onCreate()

        internetManager = InternetManager(this)
        internetManager.enable() // ENABLE ONCE
    }
}
