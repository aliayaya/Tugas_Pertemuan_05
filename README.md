# Katalog Artikel

Aplikasi Android berbasis Kotlin dan Jetpack Compose untuk menampilkan katalog artikel dari REST API JSONPlaceholder. Aplikasi ini dikembangkan menggunakan arsitektur MVVM (Model-View-ViewModel) dengan Unidirectional Data Flow (UDF), Retrofit untuk jaringan HTTP, StateFlow, serta Jetpack DataStore Preferences untuk **Tugas Pertemuan 8**.

## Identitas Mahasiswa

- **Nama**: Alia Fellanitami Achyar
- **NIM**: 0102523010
- **Program Studi**: Informatika
- **Universitas**: Universitas Al Azhar Indonesia
- **Mata Kuliah**: Pemrograman Bergerak

---

## Fitur Utama

1. **Katalog Artikel & Pencarian (Home Screen)**
   - Menampilkan kartu identitas mahasiswa.
   - Mengambil data artikel secara real-time dari REST API JSONPlaceholder (`/posts`).
   - Fitur pencarian kueri instan berdasarkan judul atau isi artikel.
   - Menampilkan daftar artikel menggunakan `LazyColumn`.
   - Penanganan UI State lengkap: **Loading** (indikator putar), **Success** (daftar artikel), **Empty** (tidak ditemukan), dan **Error / Offline** (tombol Coba Lagi / Retry).

2. **Detail Artikel (Detail Screen)**
   - Menampilkan rincian lengkap artikel berdasarkan `postId` yang dipilih melalui Navigation Compose.
   - Menampilkan ID artikel, User ID, judul, dan isi teks artikel secara penuh.
   - Tombol kembali dan penanganan *non-happy path* jika ID artikel tidak ditemukan.

3. **Pengaturan Aplikasi (Settings & Preferences)**
   - **Mode Gelap (Dark Mode)**: Pengaturan tema aplikasi yang tersimpan secara persisten menggunakan Jetpack DataStore Preferences.
   - **Pengurutan Artikel (Sort Order)**: Opsi pengurutan berdasarkan Judul (*By Title*) atau ID (*By ID*) yang memengaruhi urutan daftar artikel secara dinamis.

---

## Teknologi yang Digunakan

- **Bahasa**: Kotlin
- **UI Toolkit**: Jetpack Compose & Material 3 (Dynamic Theme)
- **Arsitektur**: MVVM + Unidirectional Data Flow (UDF)
- **Networking**: Retrofit 2 (`com.squareup.retrofit2:retrofit`) & Gson Converter
- **State Management**: `StateFlow` & `collectAsStateWithLifecycle()`
- **State Holders**: `HomeViewModel`, `DetailViewModel`, `SettingsViewModel`
- **Navigasi**: Navigation Compose dengan Type-Safe Routes (`kotlinx.serialization`)
- **Penyimpanan Preferensi**: Jetpack DataStore Preferences (`UserPreferencesRepository`)

---

## Struktur Package

```text
com.example.katalogmatakuliah/
│
├── data/
│   ├── Post.kt                      # Model data / DTO untuk Artikel
│   ├── PostRepository.kt            # Repository penghubung API & ViewModel
│   └── remote/
│       ├── ApiService.kt            # Interface endpoint Retrofit
│       └── RetrofitClient.kt        # Konfigurasi instance Retrofit
│
├── datastore/
│   ├── SortOrder.kt                 # Enum pengurutan artikel
│   └── UserPreferencesRepository.kt # DataStore untuk Dark Mode & Sort
│
├── navigation/
│   └── AppNavigation.kt             # Grafik navigasi type-safe
│
├── ui/
│   ├── screens/
│   │   ├── DetailScreen.kt          # Halaman detail artikel
│   │   ├── HomeScreen.kt            # Halaman utama katalog artikel
│   │   └── SettingsScreen.kt        # Halaman pengaturan aplikasi
│   ├── state/
│   │   ├── DetailUiState.kt         # State UI Detail
│   │   ├── HomeUiState.kt           # State UI Home (Loading, Error, Posts)
│   │   └── SettingsUiState.kt       # State UI Settings
│   ├── theme/
│   │   └── ...                      # Tema Material 3 & Color
│   └── viewmodel/
│       ├── DetailViewModel.kt       # ViewModel Detail Artikel
│       ├── HomeViewModel.kt         # ViewModel Katalog & Pencarian
│       └── SettingsViewModel.kt     # ViewModel Pengaturan
│
└── MainActivity.kt                  # Entry point aplikasi
```

---

## Endpoint REST API (JSONPlaceholder)

- **Base URL**: `https://jsonplaceholder.typicode.com/`
- **Endpoint Daftar Artikel**: `GET /posts` (Mengambil seluruh daftar artikel)
- **Endpoint Detail Artikel**: `GET /posts/{id}` (Mengambil artikel spesifik berdasarkan ID)

---

## Penanganan UI State & Jaringan

Aplikasi mengimplementasikan penanganan state asinkron secara robust:
- **Loading State**: Ditampilkan saat proses pengambilan data dari internet berlangsung.
- **Success State**: Menampilkan data `List<Post>` di dalam `LazyColumn`.
- **Error State / Offline**: Menangkap kegagalan jaringan atau kesalahan endpoint, menampilkan pesan error ramah pengguna, serta menyediakan tombol **Coba Lagi (Retry)**.

---

## Cara Menjalankan Aplikasi

1. Buka folder project di **Android Studio**.
2. Pastikan koneksi internet aktif (untuk mengunduh dependensi Gradle dan mengakses REST API JSONPlaceholder).
3. Lakukan Sync Gradle (`File > Sync Project with Gradle Files`).
4. Jalankan emulator Android atau perangkat fisik.
5. Klik **Run ('app')** atau tekan `Shift + F10`.

---

## Hasil Pengujian Aktual

- **Gradle Build**: Berhasil dikompilasi tanpa error (`Build finished successfully.`).
- **REST API Integration**: Berhasil mengambil data artikel dari JSONPlaceholder (`/posts`).
- **Pencarian & Sorting**: Berfungsi menyaring artikel dan mengurutkan berdasarkan judul atau ID.
- **Dark Mode**: Berfungsi dan tersimpan persisten melalui DataStore.
- **Error & Retry Handling**: Berhasil menangani kondisi offline dengan menampilkan pesan error dan tombol *Coba Lagi*.

---

## Deklarasi Penggunaan AI

Aplikasi ini dikembangkan dengan bantuan kecerdasan buatan (AI) sebagai asisten pengembangan (*assistant tool*) untuk membantu penerapan integrasi Retrofit, arsitektur MVVM, pengelolaan UI State, serta penyusunan dokumentasi proyek.
