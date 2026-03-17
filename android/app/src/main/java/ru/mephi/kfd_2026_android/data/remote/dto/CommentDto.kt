package ru.mephi.kfd_2026_android.data.remote.dto

data class CommentDto(
    val id: Long,
    val text: String,
    val author: UserDto,
    val createdAt: String
)
