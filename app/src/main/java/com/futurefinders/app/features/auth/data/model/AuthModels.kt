package com.futurefinders.app.features.auth.data.model

import com.futurefinders.app.R
import com.futurefinders.app.features.auth.domain.UserRole

data class LoginRequest(
    val email: String,
    val password: String
)

data class LoginResponse(
    val token: String,
    val userId: String
)
data class AuthUser(
    val uid: String,
    val email: String?,
    val displayName: String?,
    val photoUrl: String?,
    val isEmailVerified: Boolean,
    val role: UserRole? = null
)
