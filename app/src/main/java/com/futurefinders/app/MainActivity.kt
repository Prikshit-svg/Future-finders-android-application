package com.futurefinders.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

import com.futurefinders.app.core.theme.FutureFindersTheme
import com.futurefinders.app.features.auth.data.GoogleAuthClient
import com.futurefinders.app.features.auth.presentation.AuthViewModel
import com.futurefinders.app.features.auth.presentation.SessionViewModel
import com.futurefinders.app.features.auth.presentation.StudentLoginVm
import com.futurefinders.app.features.splash.presentation.SplashViewModel
import org.koin.androidx.compose.koinViewModel
import org.koin.compose.koinInject
import org.koin.core.parameter.parametersOf


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        val splashScreen = installSplashScreen()

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val splashViewModel: SplashViewModel = koinViewModel(
                parameters = { parametersOf(applicationContext) }
            )
            splashScreen.setKeepOnScreenCondition{
                splashViewModel.showSplashScreen.value
            }
            val vm: StudentLoginVm = koinViewModel()
            val authViewModel: AuthViewModel = koinViewModel()
            FutureFindersTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val googleAuthClient: GoogleAuthClient= koinInject()
                    val context=applicationContext
                    val activity=this
                    val sessionViewModel: SessionViewModel = koinViewModel()
                    Navigation(
                        modifier = Modifier.padding(innerPadding),
                        vm,
                        authViewModel,
                        googleAuthClient = googleAuthClient,
                        context = context,
                        activity = activity,
                        sessionViewModel = sessionViewModel
                    )
                }
            }
        }
    }
}


