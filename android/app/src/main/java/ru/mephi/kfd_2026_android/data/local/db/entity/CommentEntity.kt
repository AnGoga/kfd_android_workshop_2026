package ru.mephi.kfd_2026_android.data.local.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "comments")
data class CommentEntity(
    @PrimaryKey val id: Long,
    val newsId: Long,
    val text: String,
    val authorId: Long,
    val authorFullName: String,
    val authorEmail: String,
    val authorProfilePicture: String?,
    val createdAt: String
)
