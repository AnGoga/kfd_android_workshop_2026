package ru.mephi.kfd_2026_android.data.remote.dto

data class NewsDto(
    val id: Long,
    val title: String,
    val text: String,
    val imageUrl: String?,
    val author: UserDto,
    val likesCount: Long,
    val createdAt: String
)

data class PageDto<T>(
    val content: List<T>,
    val totalElements: Long,
    val totalPages: Int,
    val number: Int,
    val size: Int,
    val last: Boolean
)
