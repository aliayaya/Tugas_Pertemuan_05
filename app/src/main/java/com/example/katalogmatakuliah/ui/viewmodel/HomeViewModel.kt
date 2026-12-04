package com.example.katalogmatakuliah.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.katalogmatakuliah.data.Post
import com.example.katalogmatakuliah.data.PostRepository
import com.example.katalogmatakuliah.datastore.SortOrder
import com.example.katalogmatakuliah.datastore.UserPreferencesRepository
import com.example.katalogmatakuliah.ui.state.HomeUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel(application: Application) : AndroidViewModel(application) {
    private val userPreferencesRepository = UserPreferencesRepository.getInstance(application)
    private val searchQueryFlow = MutableStateFlow("")
    private val rawPostsFlow = MutableStateFlow<List<Post>>(emptyList())
    private val isLoadingFlow = MutableStateFlow(false)
    private val errorFlow = MutableStateFlow<String?>(null)

    val uiState: StateFlow<HomeUiState> = combine(
        rawPostsFlow,
        searchQueryFlow,
        userPreferencesRepository.sortOrderFlow,
        isLoadingFlow,
        errorFlow
    ) { posts, query, sortOrder, isLoading, error ->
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
            isLoading = isLoading,
            errorMessage = error,
            searchQuery = query,
            sortOrder = sortOrder,
            isEmpty = sorted.isEmpty() && !isLoading && error == null,
            totalCount = posts.size
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = HomeUiState(isLoading = true)
    )

    init {
        loadPosts()
    }

    fun loadPosts() {
        viewModelScope.launch {
            isLoadingFlow.value = true
            errorFlow.value = null
            val result = PostRepository.getPosts()
            result.fold(
                onSuccess = { posts ->
                    rawPostsFlow.value = posts
                    isLoadingFlow.value = false
                },
                onFailure = { exception ->
                    errorFlow.value = exception.localizedMessage ?: "Gagal memuat data artikel dari server."
                    isLoadingFlow.value = false
                }
            )
        }
    }

    fun onSearchQueryChanged(query: String) {
        searchQueryFlow.value = query
    }
}
