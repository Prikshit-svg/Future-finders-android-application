package com.futurefinders.app.features.auth.data

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await


class FirebaseAuthDataSource(
    private val firebaseAuth: FirebaseAuth
) {

    suspend fun register(email: String, password: String) =
        firebaseAuth.createUserWithEmailAndPassword(
            email,
            password
        ).await().user

    suspend fun login(email: String, password: String) =
        firebaseAuth.signInWithEmailAndPassword(
            email,
            password
        ).await().user

    suspend fun signInWithGoogle(idToken: String) =
        firebaseAuth.signInWithCredential(
            GoogleAuthProvider.getCredential(idToken, null)
        ).await().user

    suspend fun sendEmailVerification() {
        firebaseAuth.currentUser
            ?.sendEmailVerification()
            ?.await()
            ?: throw IllegalStateException("No authenticated user found")
    }

    suspend fun sendPasswordResetEmail(email: String) {
        firebaseAuth.sendPasswordResetEmail(email).await()
    }

    fun getCurrentUser() = firebaseAuth.currentUser

    suspend fun reloadUser() {
        val user = firebaseAuth.currentUser
            ?: throw IllegalStateException("No authenticated user")

        user.reload().await()
    }

    suspend fun resendVerificationEmail() {
        val user = firebaseAuth.currentUser
            ?: throw IllegalStateException("No authenticated user")

        if (user.isEmailVerified) {
            throw IllegalStateException("Email is already verified")
        }

        user.sendEmailVerification().await()
    }
    fun signOut() {
        firebaseAuth.signOut()
    }
    // The role comes from the signed ID token, never from client-writable data.
    suspend fun getRoleClaim(forceRefresh: Boolean): Any? {
        val user = firebaseAuth.currentUser
            ?: throw IllegalStateException("No authenticated user")
        return user.getIdToken(forceRefresh).await().claims["role"]
    }
    fun authStateChanges(): Flow<String?> = callbackFlow {
        val listener = FirebaseAuth.AuthStateListener { trySend(it.currentUser?.uid) }
        firebaseAuth.addAuthStateListener(listener)
        awaitClose { firebaseAuth.removeAuthStateListener(listener) }
    }
}
