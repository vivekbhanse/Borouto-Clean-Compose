package com.reminder.borutoapp

import android.app.Application
import com.reminder.borutoapp.di.databaseModule
import com.reminder.borutoapp.di.networkModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin


class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@MyApplication)
            modules(networkModule,databaseModule)
        }
    }
}