package com.futurefinders.app.features.search.data

import kotlinx.serialization.Serializable
import retrofit2.http.GET
import retrofit2.http.Query

@Serializable
data class SearchResultItem(
    val id: Int = 0,
    val title: String = "",
    val description: String = "",
    val imageUrl: String? = null,
    val linkUrl: String = ""
)

interface SearchApiService {
    @GET("api/search")
    suspend fun search(
        @Query("q") query: String
    ): List<SearchResultItem>
}
