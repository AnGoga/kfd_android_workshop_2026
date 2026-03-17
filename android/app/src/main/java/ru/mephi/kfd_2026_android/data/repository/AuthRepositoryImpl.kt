package ru.mephi.kfd_2026_android.data.repository

import android.content.Context
import android.net.Uri
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.toRequestBody
import ru.mephi.kfd_2026_android.data.local.datastore.TokenDataStore
import ru.mephi.kfd_2026_android.data.local.db.dao.UserDao
import ru.mephi.kfd_2026_android.data.mapper.toEntity
import ru.mephi.kfd_2026_android.data.remote.api.AuthApi
import ru.mephi.kfd_2026_android.data.remote.dto.LoginRequest
import ru.mephi.kfd_2026_android.domain.common.Result
import ru.mephi.kfd_2026_android.domain.model.User
import ru.mephi.kfd_2026_android.domain.repository.AuthRepository

class AuthRepositoryImpl(
    private val authApi: AuthApi,
    private val tokenDataStore: TokenDataStore,
    private val userDao: UserDao,
    private val context: Context
) : AuthRepository {

    override suspend fun login(email: String, password: String): Result<Unit> {
        return try {
            val response = authApi.login(LoginRequest(email, password))
            val user = response.user
            tokenDataStore.saveAuth(response.token, user.id, user.email, user.fullName, user.profilePictureUrl)
            userDao.insert(user.toEntity())
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error(e.message ?: "Ошибка входа")
        }
    }

    override suspend fun register(
        email: String,
        password: String,
        fullName: String,
        photoUri: Uri?
    ): Result<Unit> {
        return try {
            val emailBody = email.toRequestBody("text/plain".toMediaType())
            val passwordBody = password.toRequestBody("text/plain".toMediaType())
            val fullNameBody = fullName.toRequestBody("text/plain".toMediaType())
            val photoPart = photoUri?.toMultipartPart(context, "profilePicture")

            val response = authApi.register(emailBody, passwordBody, fullNameBody, photoPart)
            val user = response.user
            tokenDataStore.saveAuth(response.token, user.id, user.email, user.fullName, user.profilePictureUrl)
            userDao.insert(user.toEntity())
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error(e.message ?: "Ошибка регистрации")
        }
    }

    override suspend fun logout() {
        tokenDataStore.clear()
    }

    override fun getCurrentUser(): Flow<User?> {
        return tokenDataStore.getUserInfo().map { info ->
            info?.let { User(it.id, it.email, it.fullName, it.profilePicture) }
        }
    }

    override fun isLoggedIn(): Flow<Boolean> {
        return tokenDataStore.token.map { it != null }
    }
}
