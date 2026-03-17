package com.kfd.backend.dto

import java.time.LocalDateTime

data class LoginRequest(val email: String, val password: String)

data class UserResponse(
    val id: Long,
    val email: String,
    val fullName: String,
    val profilePictureUrl: String?
)

data class AuthResponse(val token: String, val user: UserResponse)

data class NewsResponse(
    val id: Long,
    val title: String,
    val text: String,
    val imageUrl: String?,
    val author: UserResponse,
    val likesCount: Long,
    val createdAt: LocalDateTime
)

data class CommentResponse(
    val id: Long,
    val text: String,
    val author: UserResponse,
    val createdAt: LocalDateTime
)
