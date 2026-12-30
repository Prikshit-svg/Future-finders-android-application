package com.futurefinders.app

import android.app.Application
import com.futurefinders.app.di.FirebaseModule
import com.futurefinders.app.di.adminModule
import com.futurefinders.app.di.appModule
import com.futurefinders.app.features.auth.presentation.connectToEmulators
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin

class FutureFindersApp : Application() {

    override fun onCreate() {
        super.onCreate()
        connectToEmulators(this@FutureFindersApp)
        startKoin { androidContext(this@FutureFindersApp);
            modules(appModule)
            modules(FirebaseModule)
            modules(adminModule)


        }
    }
}
