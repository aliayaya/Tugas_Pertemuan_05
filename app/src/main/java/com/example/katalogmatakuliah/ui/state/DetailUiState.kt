package com.example.katalogmatakuliah.ui.state

import com.example.katalogmatakuliah.data.Post

data class DetailUiState(
    val post: Post? = null,
    val isNotFound: Boolean = false
)
