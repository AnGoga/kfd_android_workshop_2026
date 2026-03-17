package ru.mephi.kfd_2026_android.domain.repository

import android.net.Uri
import kotlinx.coroutines.flow.Flow
import ru.mephi.kfd_2026_android.domain.common.Result
import ru.mephi.kfd_2026_android.domain.model.User

interface AuthRepository {
    suspend fun login(email: String, password: String): Result<Unit>
    suspend fun register(email: String, password: String, fullName: String, photoUri: Uri?): Result<Unit>
    suspend fun logout()
    fun getCurrentUser(): Flow<User?>
    fun isLoggedIn(): Flow<Boolean>
}
