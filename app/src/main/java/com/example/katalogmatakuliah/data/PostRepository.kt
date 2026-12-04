package com.example.katalogmatakuliah.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

object PostRepository {
    private val dummyPosts = listOf(
        Post(
            userId = 1,
            id = 1,
            title = "Belajar Jetpack Compose untuk Pemula",
            body = "Jetpack Compose adalah toolkit modern Android untuk membangun UI native dengan kode yang lebih sedikit, pemeliharaan yang mudah, dan komponen yang kuat."
        ),
        Post(
            userId = 1,
            id = 2,
            title = "Memahami Arsitektur MVVM di Android",
            body = "Arsitektur Model-View-ViewModel memisahkan logika UI dari logika bisnis dan sumber data, membuat kode lebih mudah diuji dan diskalakan."
        ),
        Post(
            userId = 1,
            id = 3,
            title = "Menggunakan StateFlow dan Coroutines",
            body = "StateFlow adalah state-holder yang dapat diamati yang memancarkan pembaruan state saat ini dan baru ke pengamatnya di aplikasi Android."
        ),
        Post(
            userId = 2,
            id = 4,
            title = "Navigasi Type-Safe dengan Kotlin Serialization",
            body = "Navigation Compose kini mendukung navigasi type-safe menggunakan serialisasi Kotlin, menghindari kesalahan parameter saat navigasi antar screen."
        ),
        Post(
            userId = 2,
            id = 5,
            title = "Mengelola Preferensi Pengguna dengan DataStore",
            body = "Jetpack DataStore adalah solusi penyimpanan data modern yang menggantikan SharedPreferences dengan dukungan Coroutines dan Flow."
        ),
        Post(
            userId = 2,
            id = 6,
            title = "Pengenalan Room Database di Android",
            body = "Room menyediakan lapisan abstraksi di atas SQLite untuk memungkinkan akses database yang lebih lancar sekaligus memanfaatkan kekuatan penuh SQLite."
        ),
        Post(
            userId = 3,
            id = 7,
            title = "Penerapan Clean Architecture pada Aplikasi Mobile",
            body = "Clean Architecture membagi aplikasi menjadi beberapa lapisan independen seperti Presentation, Domain, dan Data untuk fleksibilitas maksimal."
        ),
        Post(
            userId = 3,
            id = 8,
            title = "Praktik Terbaik Desain Material 3",
            body = "Material 3 menawarkan skema warna dinamis, komponen kartu yang elegan, tipografi modern, serta pengalaman visual yang konsisten."
        ),
        Post(
            userId = 4,
            id = 9,
            title = "Mengintegrasikan REST API dengan Retrofit",
            body = "Retrofit adalah klien HTTP type-safe untuk Android dan Java yang memudahkan konsumsi layanan web RESTful dan parsing JSON."
        ),
        Post(
            userId = 4,
            id = 10,
            title = "Menguji Aplikasi Android dengan Unit Test",
            body = "Unit testing memastikan setiap unit kode individu berfungsi dengan benar sebelum digabungkan ke dalam sistem aplikasi secara keseluruhan."
        )
    )

    fun getPostsFlow(): Flow<List<Post>> = flow {
        emit(dummyPosts)
    }

    fun getPostById(id: Int): Post? {
        return dummyPosts.find { it.id == id }
    }
}
