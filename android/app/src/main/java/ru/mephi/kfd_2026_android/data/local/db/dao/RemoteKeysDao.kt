package ru.mephi.kfd_2026_android.data.local.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import ru.mephi.kfd_2026_android.data.local.db.entity.RemoteKeysEntity

@Dao
interface RemoteKeysDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(keys: List<RemoteKeysEntity>)

    @Query("SELECT * FROM remote_keys WHERE newsId = :newsId")
    suspend fun getByNewsId(newsId: Long): RemoteKeysEntity?

    @Query("DELETE FROM remote_keys")
    suspend fun deleteAll()
}
