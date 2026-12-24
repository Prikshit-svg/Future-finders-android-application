package com.futurefinders.app.features.auth.domain

import com.futurefinders.app.features.auth.data.model.AuthUser

sealed interface SessionUiState {

    data object Loading : SessionUiState

    data object Unauthenticated : SessionUiState

    data class Authenticated(
        val user: AuthUser
    ) : SessionUiState

    data class EmailVerificationRequired(
        val user: AuthUser
    ) : SessionUiState

    data class Error(
        val message: String
    ) : SessionUiState
}