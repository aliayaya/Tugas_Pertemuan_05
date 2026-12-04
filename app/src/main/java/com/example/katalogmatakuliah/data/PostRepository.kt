package com.example.katalogmatakuliah.data

import com.example.katalogmatakuliah.data.remote.RetrofitClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

object PostRepository {
    private val apiService = RetrofitClient.apiService

    suspend fun getPosts(): Result<List<Post>> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getPosts()
                Result.success(response)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    suspend fun getPostById(id: Int): Result<Post> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getPostById(id)
                Result.success(response)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
}
