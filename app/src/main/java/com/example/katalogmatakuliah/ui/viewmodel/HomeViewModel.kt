package com.example.katalogmatakuliah.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.katalogmatakuliah.data.PostRepository
import com.example.katalogmatakuliah.datastore.SortOrder
import com.example.katalogmatakuliah.datastore.UserPreferencesRepository
import com.example.katalogmatakuliah.ui.state.HomeUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

class HomeViewModel(application: Application) : AndroidViewModel(application) {
    private val userPreferencesRepository = UserPreferencesRepository.getInstance(application)
    private val searchQueryFlow = MutableStateFlow("")

    val uiState: StateFlow<HomeUiState> = combine(
        PostRepository.getPostsFlow(),
        searchQueryFlow,
        userPreferencesRepository.sortOrderFlow
    ) { posts, query, sortOrder ->
        val filtered = if (query.isBlank()) {
            posts
        } else {
            posts.filter { post ->
                post.title.contains(query, ignoreCase = true) ||
                        post.body.contains(query, ignoreCase = true)
            }
        }

        val sorted = when (sortOrder) {
            SortOrder.BY_TITLE -> filtered.sortedBy { it.title }
            SortOrder.BY_ID -> filtered.sortedBy { it.id }
        }

        HomeUiState(
            posts = sorted,
            searchQuery = query,
            sortOrder = sortOrder,
            isEmpty = sorted.isEmpty(),
            totalCount = posts.size
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = HomeUiState()
    )

    fun onSearchQueryChanged(query: String) {
        searchQueryFlow.value = query
    }
}
