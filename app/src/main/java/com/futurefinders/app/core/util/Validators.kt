package com.futurefinders.app.core.util

object Validators {
    fun isValidEmail(email: String): Boolean {
        return email.contains("@")
    }

    fun isValidPassword(password: String): Boolean {
        return password.length >= 6
    }
}
