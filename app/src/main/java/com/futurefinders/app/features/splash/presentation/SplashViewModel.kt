package com.futurefinders.app.features.splash.presentation

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.time.delay
import kotlin.time.Duration.Companion.milliseconds

class SplashViewModel(context: Context) : ViewModel() {
    val showSplashScreen = MutableStateFlow(true)
    init {
        viewModelScope.launch {
            delay(2000.milliseconds)
            showSplashScreen.value = false
        }
    }
}
