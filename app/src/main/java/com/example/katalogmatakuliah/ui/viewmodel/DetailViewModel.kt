package com.example.katalogmatakuliah.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.katalogmatakuliah.data.PostRepository
import com.example.katalogmatakuliah.ui.state.DetailUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DetailViewModel(application: Application) : AndroidViewModel(application) {
    private val _uiState = MutableStateFlow(DetailUiState())
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    fun loadPost(postId: Int) {
        viewModelScope.launch {
            _uiState.value = DetailUiState(isLoading = true)
            val result = PostRepository.getPostById(postId)
            result.fold(
                onSuccess = { post ->
                    _uiState.value = DetailUiState(post = post, isLoading = false, isNotFound = false)
                },
                onFailure = { exception ->
                    _uiState.value = DetailUiState(
                        post = null,
                        isLoading = false,
                        errorMessage = exception.localizedMessage ?: "Gagal memuat detail artikel.",
                        isNotFound = true
                    )
                }
            )
        }
    }
}
