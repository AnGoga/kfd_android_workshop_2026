package ru.mephi.kfd_2026_android.data.local.db.entity

import androidx.room.Entity

@Entity(tableName = "likes", primaryKeys = ["newsId", "userId"])
data class LikeEntity(
    val newsId: Long,
    val userId: Long,
    val userFullName: String,
    val userEmail: String,
    val userProfilePicture: String?
)
