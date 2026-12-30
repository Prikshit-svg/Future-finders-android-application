package com.futurefinders.app.features.auth.presentation


import android.content.Context
import android.widget.Toast
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.futurefinders.app.features.auth.data.model.CreateFacultyUiState
import com.futurefinders.app.features.auth.data.model.FacultyClass
import com.futurefinders.app.features.auth.data.model.FacultyListItem
import com.futurefinders.app.features.auth.data.model.UsersListItem
import com.futurefinders.app.features.auth.domain.AdminRepository


import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.coroutines.cancellation.CancellationException

class AdminVm(
    private val repository: AdminRepository
): ViewModel() {
    private val _uiState = MutableStateFlow(CreateFacultyUiState())
    val uiState = _uiState.asStateFlow()
private val _users = MutableStateFlow<List<UsersListItem>>(emptyList())
    val users = _users.asStateFlow()

    private val _faculty = MutableStateFlow<List<FacultyListItem>>(emptyList())
    val faculty = _faculty.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()



    fun create(faculty: FacultyClass) {
        if (_uiState.value.isLoading) return
        if (faculty.name.isBlank() || faculty.email.isBlank() || faculty.department.isBlank()) {
            _uiState.value = CreateFacultyUiState(message = "Fill in all the fields.")
            return
        }
        _uiState.value = CreateFacultyUiState(isLoading = true)
        viewModelScope.launch {
            try {
                repository.createFaculty(faculty)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.value = CreateFacultyUiState(
                    message = e.localizedMessage ?: "Couldn't create the account."
                )
                return@launch
            }
            invite(faculty.email.trim())
        }
    }

     fun resendInvite(){
         val email = _uiState.value.pendingInviteEmail ?: return
         if (_uiState.value.isLoading) return
         _uiState.value = _uiState.value.copy(isLoading = true)
         viewModelScope.launch { invite(email) }
    }



    suspend fun invite(email: String){
        _uiState.value = try {
            repository.sendInvite(email)
            CreateFacultyUiState(message = "Account created. Invite sent to $email.", isSuccess = true)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            CreateFacultyUiState(
                message = "Account created, but the invite failed.",
                pendingInviteEmail = email
            )
        }
    }
    fun getUsers(){
        viewModelScope.launch {
            try {
                _users.value = repository.getUsers()
            } catch (e: Exception) {
                _error.value = e.localizedMessage
            }
        }
    }
    fun getFacultyUsers(context: Context){
        viewModelScope.launch {
            try {
                _faculty.value = repository.getFaculty()
            } catch (e: Exception) {
                _error.value = e.localizedMessage
                Toast.makeText(context,_error.value, Toast.LENGTH_SHORT).show()
            }
        }
    }


}