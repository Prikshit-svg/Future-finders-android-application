package com.futurefinders.app.di

import com.futurefinders.app.features.auth.data.AuthRepositoryImpl
import com.futurefinders.app.features.auth.data.FirebaseAuthDataSource
import com.futurefinders.app.features.auth.data.GoogleAuthClient
import com.futurefinders.app.features.auth.domain.AuthRepository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.functions.FirebaseFunctions
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val FirebaseModule = module{
    // FirebaseModule placeholder
    // Firebase
    single {
        FirebaseAuth.getInstance()
    }

    // Data source
    single {
        FirebaseAuthDataSource(get())
    }
    single {
        GoogleAuthClient(
            context = androidContext()
        )
    }

    // Repository
    single<AuthRepository> {
        AuthRepositoryImpl(get())
    }

}

