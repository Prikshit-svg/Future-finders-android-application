package com.futurefinders.app.features.auth.domain

import com.futurefinders.app.features.auth.data.model.AuthUser
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    // AuthRepository interface
    fun authChanges(): Flow<String?>
    suspend fun register(
        email: String,
        password: String
    ): AuthUser

    suspend fun login(
        email: String,
        password: String
    ): AuthUser

    suspend fun signInWithGoogle(
        idToken: String
    ): AuthUser

    suspend fun sendEmailVerification()

    suspend fun sendPasswordResetEmail(
        email: String
    )

    suspend fun getCurrentUser(): AuthUser?

    suspend fun signOut()

    suspend fun reloadCurrentUser(): AuthUser?

    suspend fun resendVerificationEmail()
}