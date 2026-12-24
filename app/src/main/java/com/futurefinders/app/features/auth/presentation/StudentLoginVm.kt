package com.futurefinders.app.features.auth.presentation

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class StudentLoginVm: ViewModel() {
    private val email= MutableStateFlow("")
    val emailState = email.asStateFlow()
    private val password= MutableStateFlow("")
    val passwordState = password.asStateFlow()

    private val confirmPassword= MutableStateFlow("")
    val confirmPasswordState = confirmPassword.asStateFlow()



    private val fEmail= MutableStateFlow("")
    val fEmailState = fEmail.asStateFlow()
    private val fPassword= MutableStateFlow("")
    val fPasswordState = fPassword.asStateFlow()



    private val aEmail= MutableStateFlow("")
    val aEmailState = aEmail.asStateFlow()
    private val aPassword= MutableStateFlow("")
    val aPasswordState = aPassword.asStateFlow()

fun onEmailChange(newEmail: String){
    email.value = newEmail
}
fun onPasswordChange(newPassword: String){
    password.value = newPassword

}
    fun onfEmailChange(newEmail: String){

        fEmail.value = newEmail}
    fun onfPasswordChange(newPassword: String) {
        fPassword.value = newPassword
    }
    fun onaEmailChange(newEmail: String){
        aEmail.value = newEmail
    }
    fun onaPasswordChange(newPassword: String) {
        aPassword.value = newPassword
    }
    fun onConfirmPasswordChange(newPassword: String) {
        confirmPassword.value = newPassword
    }

}