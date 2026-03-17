package ru.mephi.kfd_2026_android.data.local.db.entity

import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.Relation

@Entity(tableName = "news")
data class NewsEntity(
    @PrimaryKey val id: Long,
    val title: String,
    val text: String,
    val imageUrl: String?,
    val authorId: Long,
    val likesCount: Long,
    val createdAt: String
)

data class NewsWithAuthor(
    @Embedded val news: NewsEntity,
    @Relation(parentColumn = "authorId", entityColumn = "id")
    val author: UserEntity
)
