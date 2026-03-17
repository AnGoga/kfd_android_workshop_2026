package ru.mephi.kfd_2026_android.domain.model

import java.time.LocalDateTime

data class Comment(
    val id: Long,
    val text: String,
    val author: User,
    val createdAt: LocalDateTime
)
