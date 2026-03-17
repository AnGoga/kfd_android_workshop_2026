package ru.mephi.kfd_2026_android.domain.repository

import android.net.Uri
import kotlinx.coroutines.flow.Flow
import ru.mephi.kfd_2026_android.domain.common.Result
import ru.mephi.kfd_2026_android.domain.model.News

interface NewsRepository {
    fun getNewsPage(page: Int, size: Int): Flow<Result<List<News>>>
    fun getNewsById(id: Long): Flow<Result<News>>
    suspend fun createNews(title: String, text: String, imageUri: Uri?): Result<News>
    suspend fun updateNews(id: Long, title: String, text: String, imageUri: Uri?): Result<News>
    suspend fun deleteNews(id: Long): Result<Unit>
}
