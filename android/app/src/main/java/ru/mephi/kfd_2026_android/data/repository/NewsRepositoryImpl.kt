package ru.mephi.kfd_2026_android.data.repository

import android.content.Context
import android.net.Uri
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.RequestBody.Companion.toRequestBody
import ru.mephi.kfd_2026_android.data.local.db.dao.NewsDao
import ru.mephi.kfd_2026_android.data.local.db.dao.UserDao
import ru.mephi.kfd_2026_android.data.mapper.toDomain
import ru.mephi.kfd_2026_android.data.mapper.toEntity
import ru.mephi.kfd_2026_android.data.remote.api.NewsApi
import ru.mephi.kfd_2026_android.domain.common.Result
import ru.mephi.kfd_2026_android.domain.model.News
import ru.mephi.kfd_2026_android.domain.repository.NewsRepository

class NewsRepositoryImpl(
    private val newsApi: NewsApi,
    private val newsDao: NewsDao,
    private val userDao: UserDao,
    private val context: Context
) : NewsRepository {

    override fun getNewsPage(page: Int, size: Int): Flow<Result<List<News>>> = flow {
        if (page == 0) {
            val cached = newsDao.getAllWithAuthor()
            if (cached.isNotEmpty()) {
                emit(Result.Success(cached.map { it.toDomain() }))
            }
        }

        try {
            val response = newsApi.getNews(page, size)
            userDao.insertAll(response.content.map { it.author.toEntity() })
            if (page == 0) newsDao.deleteAll()
            newsDao.insertAll(response.content.map { it.toEntity() })

            if (page == 0) {
                val fresh = newsDao.getAllWithAuthor()
                emit(Result.Success(fresh.map { it.toDomain() }))
            } else {
                emit(Result.Success(response.content.map { it.toDomain() }))
            }
        } catch (e: Exception) {
            val cached = newsDao.getAllWithAuthor()
            if (page == 0 && cached.isEmpty()) {
                emit(Result.Error(e.message ?: "Ошибка загрузки новостей"))
            } else if (page > 0) {
                emit(Result.Error(e.message ?: "Ошибка загрузки новостей"))
            }
        }
    }

    override fun getNewsById(id: Long): Flow<Result<News>> = flow {
        val cached = newsDao.getByIdWithAuthor(id)
        if (cached != null) {
            emit(Result.Success(cached.toDomain()))
        }

        try {
            val dto = newsApi.getNewsById(id)
            userDao.insert(dto.author.toEntity())
            newsDao.insert(dto.toEntity())
            val fresh = newsDao.getByIdWithAuthor(id)!!
            emit(Result.Success(fresh.toDomain()))
        } catch (e: Exception) {
            if (cached == null) {
                emit(Result.Error(e.message ?: "Ошибка загрузки новости"))
            }
        }
    }

    override suspend fun createNews(title: String, text: String, imageUri: Uri?): Result<News> {
        return try {
            val titleBody = title.toRequestBody("text/plain".toMediaType())
            val textBody = text.toRequestBody("text/plain".toMediaType())
            val imagePart = imageUri?.toMultipartPart(context, "image")

            val dto = newsApi.createNews(titleBody, textBody, imagePart)
            userDao.insert(dto.author.toEntity())
            newsDao.insert(dto.toEntity())
            Result.Success(dto.toDomain())
        } catch (e: Exception) {
            Result.Error(e.message ?: "Ошибка создания новости")
        }
    }

    override suspend fun updateNews(id: Long, title: String, text: String, imageUri: Uri?): Result<News> {
        return try {
            val titleBody = title.toRequestBody("text/plain".toMediaType())
            val textBody = text.toRequestBody("text/plain".toMediaType())
            val imagePart = imageUri?.toMultipartPart(context, "image")

            val dto = newsApi.updateNews(id, titleBody, textBody, imagePart)
            userDao.insert(dto.author.toEntity())
            newsDao.insert(dto.toEntity())
            Result.Success(dto.toDomain())
        } catch (e: Exception) {
            Result.Error(e.message ?: "Ошибка обновления новости")
        }
    }

    override suspend fun deleteNews(id: Long): Result<Unit> {
        return try {
            newsApi.deleteNews(id)
            newsDao.deleteById(id)
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error(e.message ?: "Ошибка удаления новости")
        }
    }
}
