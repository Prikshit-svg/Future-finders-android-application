package com.futurefinders.app.features.auth.presentation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.futurefinders.app.features.auth.data.AuthRepositoryImpl
import com.futurefinders.app.features.auth.data.FirebaseAuthDataSource
import com.google.firebase.auth.FirebaseAuth


@Composable
fun ForgotPasswordScreen(authViewModel: AuthViewModel,vm: StudentLoginVm) {
    val email = vm.emailState.collectAsStateWithLifecycle().value
    val uiState by authViewModel.uiState.collectAsStateWithLifecycle()
    Column(Modifier.fillMaxSize())
    {
        OutlinedTextField(
            value = email,
            onValueChange = { vm.onEmailChange(it) },
            label = { Text("Email Address") },
            isError = uiState.emailError != null,
            supportingText = {
                uiState.emailError?.let {
                    Text(it)
                }
            }

        )
        Button(
            onClick = {
                authViewModel.sendPasswordReset(email)
            },
            enabled = !uiState.isLoading
        ) {
            Text(
                if (uiState.isLoading)
                    "Sending..."
                else
                    "Reset Password"
            )
        }
        uiState.successMessage?.let {
            Text(
                text = it,
                color = MaterialTheme.colorScheme.primary
            )
        }

        uiState.errorMessage?.let {
            Text(
                text = it,
                color = MaterialTheme.colorScheme.error
            )
        }
    }
}

@Preview
@Composable
fun ForgotPasswordScreenPreview() {
    ForgotPasswordScreen(authViewModel = AuthViewModel(AuthRepositoryImpl(FirebaseAuthDataSource(
        FirebaseAuth.getInstance())), AuthValidator()), vm = StudentLoginVm())
}