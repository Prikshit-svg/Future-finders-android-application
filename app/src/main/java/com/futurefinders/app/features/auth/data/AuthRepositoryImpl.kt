package com.futurefinders.app.features.auth.data

import com.futurefinders.app.features.auth.data.model.AuthUser
import com.futurefinders.app.features.auth.domain.AuthRepository
import com.futurefinders.app.features.auth.domain.UserRole
import com.google.firebase.FirebaseNetworkException
import com.google.firebase.auth.FirebaseAuthInvalidUserException
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.flow.Flow

class AuthRepositoryImpl (
    private val dataSource: FirebaseAuthDataSource,
    private val profiles: UserProfileDataSource? = null
) : AuthRepository {
    override fun authChanges(): Flow<String?>  = dataSource.authStateChanges()

    override suspend fun register(
        email: String,
        password: String
    ): AuthUser {
        val user = dataSource.register(email, password)
            ?: throw IllegalStateException("Registration failed")

        return user.toAuthUser()
    }

    override suspend fun login(
        email: String,
        password: String
    ): AuthUser {
        val user = dataSource.login(email, password)
            ?: throw IllegalStateException("Login failed")

        return user.toAuthUser()
    }

    override suspend fun signInWithGoogle(
        idToken: String
    ): AuthUser {
        val user = dataSource.signInWithGoogle(idToken)
            ?: throw IllegalStateException("Google sign-in failed")

        return user.toAuthUser()
    }

    override suspend fun sendEmailVerification() {
        dataSource.sendEmailVerification()
    }

    override suspend fun sendPasswordResetEmail(email: String) {
        dataSource.sendPasswordResetEmail(email)
    }

    override suspend fun getCurrentUser(): AuthUser? {
        if (dataSource.getCurrentUser() == null) return null

        try {
            dataSource.reloadUser()
        } catch (e: FirebaseNetworkException) {
            // Offline: keep the cached session.
        } catch (e: FirebaseAuthInvalidUserException) {
            // Account disabled or deleted on the server.
            dataSource.signOut()
        }

        val user = dataSource.getCurrentUser()?.toAuthUser() ?: return null

        val claim = try {
            dataSource.getRoleClaim(forceRefresh = true) // pick up new claims
        } catch (e: FirebaseNetworkException) {
            dataSource.getRoleClaim(forceRefresh = false) // offline: cached token
        }

        val role = UserRole.fromClaim(claim)
        if (role == null) {
            dataSource.signOut()
            throw IllegalStateException("This account has an invalid role.")
        }
        return user.copy(role = role)
    }

    override suspend fun signOut() {
        dataSource.signOut()
    }
    override suspend fun reloadCurrentUser(): AuthUser? {
        dataSource.reloadUser()

        return dataSource.getCurrentUser()?.toAuthUser()
    }

    override suspend fun resendVerificationEmail() {
        dataSource.resendVerificationEmail()
    }

    private fun FirebaseUser.toAuthUser() = AuthUser(
        uid = uid,
        email = email,
        displayName = displayName,
        photoUrl = photoUrl?.toString(),
        isEmailVerified = isEmailVerified
    )
}
