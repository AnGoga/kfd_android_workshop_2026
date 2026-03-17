package ru.mephi.kfd_2026_android.data.local.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import ru.mephi.kfd_2026_android.data.local.db.entity.LikeEntity

@Dao
interface LikeDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(likes: List<LikeEntity>)

    @Query("SELECT * FROM likes WHERE newsId = :newsId")
    suspend fun getByNewsId(newsId: Long): List<LikeEntity>

    @Query("DELETE FROM likes WHERE newsId = :newsId")
    suspend fun deleteByNewsId(newsId: Long)
}
