package com.futurefinders.app.features.auth.data

import android.util.Log
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.tasks.await

class UserProfileDataSource(
    private val firestore: FirebaseFirestore
) {
    // Creates users/{uid} for a student if it is missing. The rules validate every field.
    suspend fun ensureStudentProfile(uid: String, email: String) {
        val doc = firestore.collection("users").document(uid)
        try {
            if (doc.get().await().exists()) return

            // Not awaited: the write would otherwise block login while offline.
            doc.set(
                mapOf(
                    "uid" to uid,
                    "email" to email,
                    "role" to "student",
                    "isActive" to true,
                    "createdAt" to FieldValue.serverTimestamp()
                )
            ).addOnFailureListener { Log.w("UserProfile", "Profile write failed", it) }
        } catch (e: FirebaseFirestoreException) {
            // Don't block login; this runs again at the next session check.
            Log.w("UserProfile", "Profile check failed", e)
        }
    }
}