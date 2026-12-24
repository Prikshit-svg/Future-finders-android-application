package com.futurefinders.app.features.auth.domain

sealed interface UserRole {
    data object Student : UserRole
    data object Faculty : UserRole
    data object Admin : UserRole

    companion object {
        // No claim means a self-registered student. Unrecognised values give null (rejected).
        fun fromClaim(claim: Any?): UserRole? = when (claim) {
            null, "student" -> Student
            "faculty" -> Faculty
            "admin" -> Admin
            else -> null
        }
    }
}