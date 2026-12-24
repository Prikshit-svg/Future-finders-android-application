package com.futurefinders.app.core.navigation

sealed class AppDestinations(val route: String) {

    object Login : AppDestinations("login")
    object UserLogin : AppDestinations("user-login")
    object FacultyLogin : AppDestinations("faculty-login")
    object AdminLogin : AppDestinations("admin-login")
    object Register : AppDestinations("register")
    object CreateAccount : AppDestinations("create-account")
    object EmailVerification : AppDestinations("email-verification")
    object ForgotPass:AppDestinations("forgot-pass")
    object Home : AppDestinations("home")
    object FacultyHome : AppDestinations("faculty-home")
    object AdminHome : AppDestinations("admin-home")
    object Gallery : AppDestinations("gallery")
    object AiAssistant : AppDestinations("ai_assistant")
    object Courses : AppDestinations("courses")
    object Blogs : AppDestinations("blogs")
    object Vacancies : AppDestinations("vacancies")
    object Profile : AppDestinations("profile")
    object Notifications : AppDestinations("notifications")
    object Search : AppDestinations("search")
    object Settings : AppDestinations("settings")
    object About : AppDestinations("about")
}
