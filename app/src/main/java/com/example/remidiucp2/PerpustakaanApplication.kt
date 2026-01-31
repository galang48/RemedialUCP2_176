package com.example.remidiucp2

import android.app.Application
import com.example.remidiucp2.data.AppContainer
import com.example.remidiucp2.data.AppDataContainer

class PerpustakaanApplication : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppDataContainer(this)
    }
}
