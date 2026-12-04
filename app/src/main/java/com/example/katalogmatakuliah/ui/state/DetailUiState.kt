package com.example.katalogmatakuliah.ui.state

import com.example.katalogmatakuliah.data.Post

data class DetailUiState(
    val post: Post? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val isNotFound: Boolean = false
)
