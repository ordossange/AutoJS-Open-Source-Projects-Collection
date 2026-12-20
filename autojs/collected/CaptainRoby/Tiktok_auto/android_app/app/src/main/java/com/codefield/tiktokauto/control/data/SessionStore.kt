package com.codefield.tiktokauto.control.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.codefield.tiktokauto.control.BuildConfig
import kotlinx.coroutines.flow.first

private val Context.sessionDataStore by preferencesDataStore(name = "agent_session")

data class SessionSnapshot(
    val baseUrl: String,
    val token: String?,
)

class SessionStore(private val context: Context) {
    suspend fun read(): SessionSnapshot {
        val preferences = context.sessionDataStore.data.first()
        return SessionSnapshot(
            baseUrl = DEFAULT_BASE_URL.ifBlank { preferences[KEY_BASE_URL].orEmpty() },
            token = preferences[KEY_TOKEN],
        )
    }

    suspend fun saveBaseUrl(baseUrl: String) {
        context.sessionDataStore.edit { preferences ->
            preferences[KEY_BASE_URL] = baseUrl.trim()
        }
    }

    suspend fun saveSession(baseUrl: String, token: String) {
        context.sessionDataStore.edit { preferences ->
            preferences[KEY_BASE_URL] = baseUrl.trim()
            preferences[KEY_TOKEN] = token
        }
    }

    suspend fun clearSession() {
        context.sessionDataStore.edit { preferences ->
            preferences.remove(KEY_TOKEN)
        }
    }

    companion object {
        val DEFAULT_BASE_URL: String = BuildConfig.DEFAULT_BACKEND_BASE_URL

        private val KEY_BASE_URL = stringPreferencesKey("base_url")
        private val KEY_TOKEN = stringPreferencesKey("token")
    }
}
