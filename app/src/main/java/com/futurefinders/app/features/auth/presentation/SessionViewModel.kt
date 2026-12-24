package com.futurefinders.app.features.auth.presentation



import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.futurefinders.app.features.auth.domain.AuthRepository
import com.futurefinders.app.features.auth.domain.SessionUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import kotlin.coroutines.cancellation.CancellationException

class SessionViewModel(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _sessionState =
        MutableStateFlow<SessionUiState>(SessionUiState.Loading)

    val sessionState: StateFlow<SessionUiState> =
        _sessionState.asStateFlow()

    init {
        viewModelScope.launch {
            authRepository.authChanges().collectLatest { resolveSession() }
        }
    }

    fun checkSession() {
        viewModelScope.launch { resolveSession() }
    }

    private suspend fun resolveSession() {



            _sessionState.value = SessionUiState.Loading

            try {

                val user = authRepository.getCurrentUser()

                _sessionState.value = when {

                    user == null ->
                        SessionUiState.Unauthenticated

                    user.isEmailVerified ->
                        SessionUiState.Authenticated(user)

                    else ->
                        SessionUiState.EmailVerificationRequired(user)
                }

            }  catch (e: CancellationException) {
                throw e
            }catch (e: Exception) {

                _sessionState.value = SessionUiState.Error(
                    e.localizedMessage
                        ?: "Unable to restore your session."
                )
            }

    }

    fun logout() {

        viewModelScope.launch {

            try {

                authRepository.signOut()

                _sessionState.value =
                    SessionUiState.Unauthenticated

            } catch (e: Exception) {

                _sessionState.value = SessionUiState.Error(
                    e.localizedMessage ?: "Logout failed."
                )
            }
        }
    }
}