package ru.mephi.kfd_2026_android.data.local.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "remote_keys")
data class RemoteKeysEntity(
    @PrimaryKey val newsId: Long,
    val prevKey: Int?,
    val nextKey: Int?
)
