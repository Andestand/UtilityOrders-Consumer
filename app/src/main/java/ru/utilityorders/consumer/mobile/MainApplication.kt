package ru.utilityorders.consumer.mobile

import android.app.Application
import org.koin.android.ext.android.inject
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level
import ru.utilityorders.consumer.mobile.di.KoinModule
import ru.utilityorders.consumer.mobile.di.SourceModule
import ru.utilityorders.consumer.mobile.di.ViewModelsModule
import ru.utilityorders.consumer.mobile.core.Core
import ru.utilityorders.consumer.mobile.core.CoreProvider

class MainApplication: Application() {

    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidLogger(Level.DEBUG)
            androidContext(this@MainApplication)
            modules(
                ViewModelsModule,
                SourceModule,
                KoinModule
            )
        }

        val defaultCoreProvider by inject<CoreProvider>()
        Core.init(defaultCoreProvider)
    }
}