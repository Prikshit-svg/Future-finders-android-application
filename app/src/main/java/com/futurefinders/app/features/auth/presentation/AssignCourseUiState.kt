package com.futurefinders.app.features.auth.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.futurefinders.app.features.auth.domain.AdminRepository
import kotlin.coroutines.cancellation.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class AssignCourseUiState(
    val isLoading: Boolean = false,
    val message: String? = null,
    val isSuccess: Boolean = false
)

class AssignCourseViewModel(
    private val repository: AdminRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(AssignCourseUiState())
    val uiState = _uiState.asStateFlow()

    fun assign(email: String, course: String) {
        if (_uiState.value.isLoading) return
        if (email.isBlank() || course.isBlank()) {
            _uiState.value = AssignCourseUiState(message = "Fill in both fields.")
            return
        }
        _uiState.value = AssignCourseUiState(isLoading = true)
        viewModelScope.launch {
            _uiState.value = try {
                // The function lowercases the course before saving it.
                repository.assignCourse(email.trim(), course.trim())
                AssignCourseUiState(message = "Course assigned.", isSuccess = true)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                AssignCourseUiState(message = e.localizedMessage ?: "Couldn't assign the course.")
            }
        }
    }
}