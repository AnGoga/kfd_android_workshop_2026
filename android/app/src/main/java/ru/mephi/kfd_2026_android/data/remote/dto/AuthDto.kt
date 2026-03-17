package ru.mephi.kfd_2026_android.data.remote.dto

data class LoginRequest(val email: String, val password: String)

data class UserDto(
    val id: Long,
    val email: String,
    val fullName: String,
    val profilePictureUrl: String?
)

data class AuthResponse(val token: String, val user: UserDto)
