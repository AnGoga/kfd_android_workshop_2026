package ru.mephi.kfd_2026_android

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import ru.mephi.kfd_2026_android.di.appModule
import ru.mephi.kfd_2026_android.di.databaseModule
import ru.mephi.kfd_2026_android.di.networkModule
import ru.mephi.kfd_2026_android.di.viewModelModule

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@App)
            modules(databaseModule, networkModule, appModule, viewModelModule)
        }
    }
}
