package com.futurefinders.app.features.auth.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.futurefinders.app.features.auth.data.model.AuthUiState
import com.futurefinders.app.features.auth.domain.AuthRepository
import com.futurefinders.app.features.auth.domain.SessionUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.coroutines.cancellation.CancellationException

class AuthViewModel(
    private val authRepository: AuthRepository,
    private val authValidator: AuthValidator,

) : ViewModel() {

    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    fun register(email: String, password: String,confirmPassword: String) {
        if (_uiState.value.isLoading) return
        val emailError = authValidator.validateEmail(email)
        val passwordError = authValidator.validatePassword(password)
        val confirmPasswordError =
            authValidator.validateConfirmPassword(
                password,
                confirmPassword
            )

        if (emailError != null ||
            passwordError != null ||
            confirmPasswordError != null
        ) {
            _uiState.value = AuthUiState(
                emailError = emailError,
                passwordError = passwordError,
                confirmPasswordError = confirmPasswordError
            )
            return
        }

        viewModelScope.launch {
            _uiState.value = AuthUiState(isLoading = true)

            try {
                authRepository.register(email.trim(), password)

                authRepository.sendEmailVerification()

                _uiState.value = AuthUiState(
                    isEmailVerificationRequired = true,
                    successMessage = "Verification email sent. Please verify your email."
                )

            } catch (e: Exception) {
                _uiState.value = AuthUiState(
                    errorMessage = e.localizedMessage ?: "Registration failed."
                )
            }
        }

    }

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _uiState.value = AuthUiState(isLoading = true)

            try {
                val user = authRepository.login(email, password)

                if (user.isEmailVerified) {
                    _uiState.value = AuthUiState(
                        isAuthenticated = true,
                        successMessage = "Login successful."
                    )
                } else {
                    authRepository.sendEmailVerification()

                    _uiState.value = AuthUiState(
                        isEmailVerificationRequired = true,
                        errorMessage = "Please verify your email before continuing."
                    )
                }

            } catch (e: Exception) {
                _uiState.value = AuthUiState(
                    errorMessage = e.localizedMessage ?: "Login failed."
                )
            }
        }
    }

    fun sendPasswordReset(email: String) {
        viewModelScope.launch {
            _uiState.value = AuthUiState(isLoading = true)

            try {
                authRepository.sendPasswordResetEmail(email.trim())

                _uiState.value = AuthUiState(
                    successMessage =
                        "If an account exists for this email, a password reset link will be sent."
                )

            } catch (e: Exception) {
                _uiState.value = AuthUiState(
                    errorMessage = e.localizedMessage ?:"Unable to process your request. Please try again."
                )
            }
        }
    }
    fun googleSignIn(idToken: String){
        viewModelScope.launch {
            _uiState.value = AuthUiState(isLoading = true)
            try {
authRepository.signInWithGoogle(idToken)
            }catch (e: Exception) {
                _uiState.value = AuthUiState(
                    errorMessage = e.localizedMessage ?: "sign in failed."
                )
            }

        }

    }
    fun checkEmailVerification() {
        if (_uiState.value.isLoading) return

        viewModelScope.launch {
            _uiState.value = AuthUiState(isLoading = true)

            try {
                val user = authRepository.reloadCurrentUser()

                when {
                    user == null -> {
                        _uiState.value = AuthUiState(
                            errorMessage = "No authenticated user found."
                        )
                    }

                    user.isEmailVerified -> {
                        _uiState.value = AuthUiState(
                            isAuthenticated = true,
                            successMessage = "Email verified successfully."
                        )
                    }

                    else -> {
                        _uiState.value = AuthUiState(
                            isEmailVerificationRequired = true,
                            errorMessage = "Your email is not verified yet."
                        )
                    }
                }

            } catch (e: Exception) {
                _uiState.value = AuthUiState(
                    isEmailVerificationRequired = true,
                    errorMessage = e.localizedMessage
                        ?: "Unable to check verification status."
                )
            }
        }
    }


    fun resendVerificationEmail() {
        if (_uiState.value.isLoading) return

        viewModelScope.launch {
            _uiState.value = AuthUiState(isLoading = true)

            try {
                authRepository.resendVerificationEmail()

                _uiState.value = AuthUiState(
                    isEmailVerificationRequired = true,
                    successMessage = "Verification email sent again."
                )

            } catch (e: Exception) {
                _uiState.value = AuthUiState(
                    isEmailVerificationRequired = true,
                    errorMessage = e.localizedMessage
                        ?: "Unable to resend verification email."
                )
            }
        }
    }
    fun signOut() {
        viewModelScope.launch {
            authRepository.signOut()
            _uiState.value = AuthUiState()
        }
    }

    fun signInWithGoogle(idToken: String) {

        if (_uiState.value.isLoading) return

        viewModelScope.launch {

            _uiState.value = AuthUiState(
                isLoading = true
            )

            try {

                val user = authRepository.signInWithGoogle(
                    idToken
                )

                _uiState.value = AuthUiState(
                    isAuthenticated = true,
                    successMessage = "Google Sign-In successful."
                )

            } catch (e: Exception) {

                _uiState.value = AuthUiState(
                    errorMessage = e.localizedMessage
                        ?: "Google Sign-In failed."
                )
            }
        }
    }

    fun resetState() {
        _uiState.value = AuthUiState()
    }
}
