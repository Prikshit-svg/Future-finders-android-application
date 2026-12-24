package com.futurefinders.app.features.auth.presentation

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun EmailVerificationScreen(
    viewModel: AuthViewModel,
    onVerified: () -> Unit,
    onBackToLogin:()-> Unit,
    onBackToRegister: () -> Unit
) {
    BackHandler(onBack = onBackToLogin)
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(uiState.isAuthenticated) {
        if (uiState.isAuthenticated) {
            onVerified()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Verify Your Email",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "We've sent a verification link to your email address. Please verify your account to continue."
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = viewModel::checkEmailVerification,
            enabled = !uiState.isLoading
        ) {
            Text("I've Verified My Email")
        }

        TextButton(
            onClick = viewModel::resendVerificationEmail,
            enabled = !uiState.isLoading
        ) {
            Text("Resend Verification Email")
        }

        if (uiState.isLoading) {
            CircularProgressIndicator()
        }

        uiState.errorMessage?.let {
            Text(
                text = it,
                color = MaterialTheme.colorScheme.error
            )
        }

        uiState.successMessage?.let {
            Text(text = it)
        }
        TextButton(onClick = onBackToLogin) {
            Text("Use a different account")
        }
        TextButton(onClick = onBackToRegister) {
            Text("Use a different account")
        }
    }
}