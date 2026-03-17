package ru.mephi.kfd_2026_android.domain.model

data class User(
    val id: Long,
    val email: String,
    val fullName: String,
    val profilePictureUrl: String?
)
