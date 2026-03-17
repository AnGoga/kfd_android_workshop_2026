package ru.mephi.kfd_2026_android.data.local.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "auth")

class TokenDataStore(private val context: Context) {

    companion object {
        private val KEY_TOKEN = stringPreferencesKey("jwt_token")
        private val KEY_USER_ID = longPreferencesKey("user_id")
        private val KEY_USER_EMAIL = stringPreferencesKey("user_email")
        private val KEY_USER_FULL_NAME = stringPreferencesKey("user_full_name")
        private val KEY_USER_PICTURE = stringPreferencesKey("user_picture")
    }

    val token: Flow<String?> = context.dataStore.data.map { it[KEY_TOKEN] }

    val userId: Flow<Long?> = context.dataStore.data.map { it[KEY_USER_ID] }

    fun getUserInfo() = context.dataStore.data.map { prefs ->
        val id = prefs[KEY_USER_ID] ?: return@map null
        TokenUserInfo(
            id = id,
            email = prefs[KEY_USER_EMAIL] ?: "",
            fullName = prefs[KEY_USER_FULL_NAME] ?: "",
            profilePicture = prefs[KEY_USER_PICTURE]
        )
    }

    suspend fun saveAuth(token: String, userId: Long, email: String, fullName: String, picture: String?) {
        context.dataStore.edit { prefs ->
            prefs[KEY_TOKEN] = token
            prefs[KEY_USER_ID] = userId
            prefs[KEY_USER_EMAIL] = email
            prefs[KEY_USER_FULL_NAME] = fullName
            if (picture != null) prefs[KEY_USER_PICTURE] = picture
            else prefs.remove(KEY_USER_PICTURE)
        }
    }

    suspend fun clear() {
        context.dataStore.edit { it.clear() }
    }
}

data class TokenUserInfo(
    val id: Long,
    val email: String,
    val fullName: String,
    val profilePicture: String?
)
