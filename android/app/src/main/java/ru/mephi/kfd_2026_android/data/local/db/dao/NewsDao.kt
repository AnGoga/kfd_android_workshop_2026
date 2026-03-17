package ru.mephi.kfd_2026_android.data.local.db.dao

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import ru.mephi.kfd_2026_android.data.local.db.entity.NewsEntity
import ru.mephi.kfd_2026_android.data.local.db.entity.NewsWithAuthor

@Dao
interface NewsDao {
    @Transaction
    @Query("SELECT * FROM news ORDER BY createdAt DESC")
    suspend fun getAllWithAuthor(): List<NewsWithAuthor>

    @Transaction
    @Query("SELECT * FROM news ORDER BY createdAt DESC")
    fun getAllWithAuthorPaging(): PagingSource<Int, NewsWithAuthor>

    @Transaction
    @Query("SELECT * FROM news WHERE id = :id")
    suspend fun getByIdWithAuthor(id: Long): NewsWithAuthor?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(news: List<NewsEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(news: NewsEntity)

    @Query("DELETE FROM news WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("DELETE FROM news")
    suspend fun deleteAll()
}
