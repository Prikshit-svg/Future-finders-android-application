package com.futurefinders.app.features.auth.data.model


data class CreateFacultyUiState(
    val isLoading: Boolean = false,
    val message: String? = null,
    val isSuccess: Boolean = false,
    val pendingInviteEmail: String? = null // account exists, email not sent

)
