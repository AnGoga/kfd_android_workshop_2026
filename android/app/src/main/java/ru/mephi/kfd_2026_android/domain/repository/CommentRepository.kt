package ru.mephi.kfd_2026_android.domain.repository

import kotlinx.coroutines.flow.Flow
import ru.mephi.kfd_2026_android.domain.common.Result
import ru.mephi.kfd_2026_android.domain.model.Comment

interface CommentRepository {
    fun getComments(newsId: Long): Flow<Result<List<Comment>>>
    suspend fun addComment(newsId: Long, text: String): Result<Comment>
}
