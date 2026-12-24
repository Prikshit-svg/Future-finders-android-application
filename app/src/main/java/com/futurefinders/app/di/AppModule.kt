package com.futurefinders.app.di
import android.content.Context
import com.futurefinders.app.features.auth.presentation.AuthValidator
import com.futurefinders.app.features.auth.presentation.AuthViewModel
import com.futurefinders.app.features.auth.presentation.SessionViewModel
import com.futurefinders.app.features.auth.presentation.StudentLoginVm
import com.futurefinders.app.features.splash.presentation.SplashViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    // Declare that SplashViewModel accepts a Context parameter
    viewModel { (context: Context) ->
        SplashViewModel(context = context)
    }
    viewModel {
        StudentLoginVm()
    }
    viewModel {
        AuthViewModel(get(), get())
    }
    single {
        AuthValidator()
    }
    viewModel {
        SessionViewModel(
            authRepository = get()
        )
    }


}