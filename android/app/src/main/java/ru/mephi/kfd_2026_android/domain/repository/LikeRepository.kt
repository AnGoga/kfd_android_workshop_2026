package ru.mephi.kfd_2026_android.domain.repository

import kotlinx.coroutines.flow.Flow
import ru.mephi.kfd_2026_android.domain.common.Result
import ru.mephi.kfd_2026_android.domain.model.User

interface LikeRepository {
    suspend fun toggleLike(newsId: Long): Result<Boolean>
    fun getLikes(newsId: Long): Flow<Result<List<User>>>
}
