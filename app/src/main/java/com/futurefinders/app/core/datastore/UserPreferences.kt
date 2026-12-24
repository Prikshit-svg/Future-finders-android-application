package com.futurefinders.app.core.datastore

data class UserPreferences(
    val isLoggedIn: Boolean = false,
    val userId: String? = null
)
