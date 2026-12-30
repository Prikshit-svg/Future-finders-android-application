package com.futurefinders.app.features.auth.data

import com.futurefinders.app.features.auth.data.model.FacultyClass
import com.futurefinders.app.features.auth.data.model.FacultyListItem
import com.futurefinders.app.features.auth.data.model.UsersListItem
import com.futurefinders.app.features.auth.domain.AdminRepository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.functions.FirebaseFunctions
import kotlinx.coroutines.tasks.await

class AdminRepositoryImpl(
    private val functions: FirebaseFunctions,
    private val auth: FirebaseAuth
): AdminRepository{
    override suspend fun createFaculty(faculty: FacultyClass) {
functions.getHttpsCallable("createFacultyAccount")
    .call(mapOf("email" to faculty.email, "name" to faculty.name, "department" to faculty.department))
    .await()
    }

    override suspend fun sendInvite(email: String) {
auth.sendPasswordResetEmail(email).await()
    }

    override suspend fun assignCourse(email: String, course: String) {
        functions.getHttpsCallable("assignCourse").call(mapOf("email" to email, "course" to course)).await()
    }

    override suspend fun getUsers(): List<UsersListItem> {
        return FirebaseFirestore.getInstance()
            .collection("users")
            .whereEqualTo("role", "student")
            .get()
            .await()
            .documents
            .mapNotNull { doc ->
                UsersListItem(
                    email = doc.getString("email").orEmpty(),
                    role = doc.getString("role").orEmpty()
                )

                 }
    }

    override suspend fun getFaculty(): List<FacultyListItem> {
        return FirebaseFirestore.getInstance()
            .collection("users")
            .whereEqualTo("role", "faculty")
            .get()
            .await()
            .documents
            .mapNotNull { doc ->
                FacultyListItem(
                    name = doc.getString("name").orEmpty(),
                    email = doc.getString("email").orEmpty(),
                 department = doc.getString("department").orEmpty()
                )

            }
    }

}