package com.futurefinders.app.features.auth.presentation

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class FacultyLoginVm: ViewModel() {
    private val email= MutableStateFlow("")
    val emailState = email.asStateFlow()
    private val password= MutableStateFlow("")
    val passwordState = password.asStateFlow()
    fun onEmailChange(newEmail: String){
        email.value = newEmail
    }
    fun onPasswordChange(newPassword: String){
        password.value = newPassword

    }
}