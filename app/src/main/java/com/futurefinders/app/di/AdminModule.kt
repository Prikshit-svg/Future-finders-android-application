package com.futurefinders.app.di

import com.futurefinders.app.features.auth.data.AdminRepositoryImpl
import com.futurefinders.app.features.auth.domain.AdminRepository

import com.futurefinders.app.features.auth.presentation.AdminVm
import com.futurefinders.app.features.auth.presentation.AssignCourseViewModel
import com.google.firebase.functions.FirebaseFunctions
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val adminModule=module {
    single { FirebaseFunctions.getInstance("asia-south1") }
    single<AdminRepository> { AdminRepositoryImpl(get(), get()) }
    viewModel { AdminVm(get()) }
    viewModel { AssignCourseViewModel(get()) }
}