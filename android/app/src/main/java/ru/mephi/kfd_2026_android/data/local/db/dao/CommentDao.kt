package ru.mephi.kfd_2026_android.data.local.db.dao

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import ru.mephi.kfd_2026_android.data.local.db.entity.CommentEntity

@Dao
interface CommentDao {
    @Query("SELECT * FROM comments WHERE newsId = :newsId ORDER BY createdAt ASC")
    fun getByNewsIdPaging(newsId: Long): PagingSource<Int, CommentEntity>

    @Query("SELECT * FROM comments WHERE newsId = :newsId ORDER BY createdAt ASC")
    suspend fun getByNewsId(newsId: Long): List<CommentEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(comments: List<CommentEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(comment: CommentEntity)

    @Query("DELETE FROM comments WHERE newsId = :newsId")
    suspend fun deleteByNewsId(newsId: Long)
}
