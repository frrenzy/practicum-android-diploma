package ru.practicum.android.diploma

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import ru.practicum.android.diploma.common.di.appModule
import ru.practicum.android.diploma.common.di.detailModule
import ru.practicum.android.diploma.common.di.searchModule

class App : Application() {

    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@App)
            modules(
                appModule,
                searchModule,
                detailModule,
            )
        }

    }

    companion object {
        const val SHARED_PREF_KEY = "diploma-shared-pref-key"
    }
}
