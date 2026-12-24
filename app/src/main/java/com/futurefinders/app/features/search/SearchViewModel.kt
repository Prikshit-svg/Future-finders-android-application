package com.futurefinders.app.features.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.futurefinders.app.core.common.Result
import com.futurefinders.app.features.search.data.SearchResultItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SearchViewModel : ViewModel() {

    private val _searchResults = MutableStateFlow<Result<List<SearchResultItem>>>(Result.Success(emptyList()))
    val searchResults: StateFlow<Result<List<SearchResultItem>>> = _searchResults.asStateFlow()

    fun performSearch(query: String) {
        if (query.isBlank()) return

        viewModelScope.launch {
            _searchResults.value = Result.Loading
            try {
                // Example results for futurefinders.in
                val results = listOf(
                    SearchResultItem(
                        id = 1,
                        title = "FutureFinders Courses & Programs",
                        description = "Explore trending technical courses and career guidance at futurefinders.in",
                        imageUrl = "https://futurefinders.in/logo.png",
                        linkUrl = "https://futurefinders.in/courses"
                    ),
                    SearchResultItem(
                        id = 2,
                        title = "Latest Job Vacancies",
                        description = "Find recent career updates and placement opportunities.",
                        imageUrl = "https://futurefinders.in/logo.png",
                        linkUrl = "https://futurefinders.in/vacancies"
                    )
                )
                _searchResults.value = Result.Success(results)
            } catch (e: Exception) {
                _searchResults.value = Result.Error(e, e.message ?: "Failed to fetch results")
            }
        }
    }
}
