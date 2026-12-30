package com.futurefinders.app.features.auth.domain

import com.futurefinders.app.features.auth.data.model.FacultyClass
import com.futurefinders.app.features.auth.data.model.FacultyListItem
import com.futurefinders.app.features.auth.data.model.UsersListItem

interface AdminRepository {
    suspend fun createFaculty(faculty: FacultyClass)
    suspend fun sendInvite(email: String)
    suspend fun assignCourse(email: String, course: String)
    suspend fun getUsers(): List<UsersListItem>
    suspend fun getFaculty(): List<FacultyListItem>
}