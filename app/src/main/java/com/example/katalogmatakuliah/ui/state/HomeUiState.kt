package com.example.katalogmatakuliah.ui.state

import com.example.katalogmatakuliah.data.Post
import com.example.katalogmatakuliah.datastore.SortOrder

data class HomeUiState(
    val posts: List<Post> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val searchQuery: String = "",
    val sortOrder: SortOrder = SortOrder.BY_TITLE,
    val isEmpty: Boolean = false,
    val totalCount: Int = 0,
)
