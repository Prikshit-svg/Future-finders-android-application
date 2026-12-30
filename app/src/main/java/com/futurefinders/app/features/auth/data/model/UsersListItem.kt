package com.futurefinders.app.features.auth.data.model


data class UsersListItem(val email: String, val role: String,val name:String?=null)

data class FacultyListItem(val email: String, val name: String, val department: String)