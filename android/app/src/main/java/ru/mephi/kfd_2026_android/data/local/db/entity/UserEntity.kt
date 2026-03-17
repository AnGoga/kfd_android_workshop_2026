package ru.mephi.kfd_2026_android.data.local.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val id: Long,
    val email: String,
    val fullName: String,
    val profilePicture: String?
)
