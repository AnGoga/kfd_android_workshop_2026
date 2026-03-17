package ru.mephi.kfd_2026_android.domain.model

import java.time.LocalDateTime

data class News(
    val id: Long,
    val title: String,
    val text: String,
    val imageUrl: String?,
    val author: User,
    val likesCount: Long,
    val createdAt: LocalDateTime
)
