package com.futurefinders.app.features.auth.presentation

class AuthValidator {

    fun validateEmail(email: String): String? {
        if (email.isBlank()) {
            return "Email is required"
        }

        if (!android.util.Patterns.EMAIL_ADDRESS
                .matcher(email)
                .matches()
        ) {
            return "Enter a valid email address"
        }

        return null
    }

    fun validatePassword(password: String): String? {
        if (password.isBlank()) {
            return "Password is required"
        }

        if (password.length < 8) {
            return "Password must contain at least 8 characters"
        }

        return null
    }

    fun validateConfirmPassword(
        password: String,
        confirmPassword: String
    ): String? {
        if (confirmPassword.isBlank()) {
            return "Please confirm your password"
        }

        if (password != confirmPassword) {
            return "Passwords do not match"
        }

        return null
    }
}