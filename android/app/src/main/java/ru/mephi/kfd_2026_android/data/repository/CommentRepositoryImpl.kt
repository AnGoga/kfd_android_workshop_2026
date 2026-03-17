package ru.mephi.kfd_2026_android.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.RequestBody.Companion.toRequestBody
import ru.mephi.kfd_2026_android.data.local.db.dao.CommentDao
import ru.mephi.kfd_2026_android.data.mapper.toDomain
import ru.mephi.kfd_2026_android.data.mapper.toEntity
import ru.mephi.kfd_2026_android.data.remote.api.NewsApi
import ru.mephi.kfd_2026_android.domain.common.Result
import ru.mephi.kfd_2026_android.domain.model.Comment
import ru.mephi.kfd_2026_android.domain.repository.CommentRepository

class CommentRepositoryImpl(
    private val newsApi: NewsApi,
    private val commentDao: CommentDao
) : CommentRepository {

    override fun getComments(newsId: Long): Flow<Result<List<Comment>>> = flow {
        val cached = commentDao.getByNewsId(newsId)
        if (cached.isNotEmpty()) {
            emit(Result.Success(cached.map { it.toDomain() }))
        }

        try {
            val allComments = mutableListOf<Comment>()
            var page = 0
            var isLast = false

            while (!isLast) {
                val response = newsApi.getComments(newsId, page, 50)
                commentDao.insertAll(response.content.map { it.toEntity(newsId) })
                allComments.addAll(response.content.map { it.toDomain() })
                isLast = response.last
                page++
            }

            val fresh = commentDao.getByNewsId(newsId)
            emit(Result.Success(fresh.map { it.toDomain() }))
        } catch (e: Exception) {
            if (cached.isEmpty()) {
                emit(Result.Error(e.message ?: "Ошибка загрузки комментариев"))
            }
        }
    }

    override suspend fun addComment(newsId: Long, text: String): Result<Comment> {
        return try {
            val textBody = text.toRequestBody("text/plain".toMediaType())
            val dto = newsApi.addComment(newsId, textBody)
            commentDao.insert(dto.toEntity(newsId))
            Result.Success(dto.toDomain())
        } catch (e: Exception) {
            Result.Error(e.message ?: "Ошибка добавления комментария")
        }
    }
}
