package ru.mephi.kfd_2026_android.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import ru.mephi.kfd_2026_android.data.local.db.dao.LikeDao
import ru.mephi.kfd_2026_android.data.mapper.toDomain
import ru.mephi.kfd_2026_android.data.mapper.toLikeEntity
import ru.mephi.kfd_2026_android.data.remote.api.NewsApi
import ru.mephi.kfd_2026_android.domain.common.Result
import ru.mephi.kfd_2026_android.domain.model.User
import ru.mephi.kfd_2026_android.domain.repository.LikeRepository

class LikeRepositoryImpl(
    private val newsApi: NewsApi,
    private val likeDao: LikeDao
) : LikeRepository {

    override suspend fun toggleLike(newsId: Long): Result<Boolean> {
        return try {
            val response = newsApi.toggleLike(newsId)
            val liked = response["liked"] ?: false
            val users = newsApi.getLikes(newsId)
            likeDao.deleteByNewsId(newsId)
            likeDao.insertAll(users.map { it.toLikeEntity(newsId) })
            Result.Success(liked)
        } catch (e: Exception) {
            Result.Error(e.message ?: "Ошибка")
        }
    }

    override fun getLikes(newsId: Long): Flow<Result<List<User>>> = flow {
        val cached = likeDao.getByNewsId(newsId)
        if (cached.isNotEmpty()) {
            emit(Result.Success(cached.map { it.toDomain() }))
        }

        try {
            val users = newsApi.getLikes(newsId)
            likeDao.deleteByNewsId(newsId)
            likeDao.insertAll(users.map { it.toLikeEntity(newsId) })
            val fresh = likeDao.getByNewsId(newsId)
            emit(Result.Success(fresh.map { it.toDomain() }))
        } catch (e: Exception) {
            if (cached.isEmpty()) {
                emit(Result.Error(e.message ?: "Ошибка загрузки лайков"))
            }
        }
    }
}
