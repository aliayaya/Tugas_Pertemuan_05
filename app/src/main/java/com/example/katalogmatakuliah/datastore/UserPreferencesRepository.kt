package com.example.katalogmatakuliah.datastore

import android.annotation.SuppressLint
import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "user_preferences")

@SuppressLint("StaticFieldLeak")
class UserPreferencesRepository private constructor(context: Context) {
    private val applicationContext = context.applicationContext

    val isDarkModeFlow: Flow<Boolean> = applicationContext.dataStore.data.map { preferences ->
        preferences[IS_DARK_MODE] ?: true
    }

    val sortOrderFlow: Flow<SortOrder> = applicationContext.dataStore.data.map { preferences ->
        val sortName = preferences[SORT_ORDER] ?: SortOrder.BY_TITLE.name
        try {
            SortOrder.valueOf(sortName)
        } catch (_: Exception) {
            SortOrder.BY_TITLE
        }
    }

    suspend fun setDarkMode(enabled: Boolean) {
        applicationContext.dataStore.edit { preferences ->
            preferences[IS_DARK_MODE] = enabled
        }
    }

    suspend fun setSortOrder(sortOrder: SortOrder) {
        applicationContext.dataStore.edit { preferences ->
            preferences[SORT_ORDER] = sortOrder.name
        }
    }

    companion object {
        private val IS_DARK_MODE = booleanPreferencesKey("is_dark_mode")
        private val SORT_ORDER = stringPreferencesKey("sort_order")

        @Volatile
        private var INSTANCE: UserPreferencesRepository? = null

        fun getInstance(context: Context): UserPreferencesRepository {
            return INSTANCE ?: synchronized(this) {
                val instance = UserPreferencesRepository(context.applicationContext)
                INSTANCE = instance
                instance
            }
        }
    }
}
