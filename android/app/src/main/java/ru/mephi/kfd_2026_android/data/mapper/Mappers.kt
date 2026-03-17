package ru.mephi.kfd_2026_android.data.mapper

import ru.mephi.kfd_2026_android.data.local.db.entity.CommentEntity
import ru.mephi.kfd_2026_android.data.local.db.entity.LikeEntity
import ru.mephi.kfd_2026_android.data.local.db.entity.NewsEntity
import ru.mephi.kfd_2026_android.data.local.db.entity.NewsWithAuthor
import ru.mephi.kfd_2026_android.data.local.db.entity.UserEntity
import ru.mephi.kfd_2026_android.data.remote.dto.CommentDto
import ru.mephi.kfd_2026_android.data.remote.dto.NewsDto
import ru.mephi.kfd_2026_android.data.remote.dto.UserDto
import ru.mephi.kfd_2026_android.domain.model.Comment
import ru.mephi.kfd_2026_android.domain.model.News
import ru.mephi.kfd_2026_android.domain.model.User
import java.time.LocalDateTime

fun UserDto.toEntity() = UserEntity(id, email, fullName, profilePictureUrl)

fun UserDto.toDomain() = User(id, email, fullName, profilePictureUrl)

fun UserEntity.toDomain() = User(id, email, fullName, profilePicture)

fun NewsDto.toEntity() = NewsEntity(id, title, text, imageUrl, author.id, likesCount, createdAt)

fun NewsWithAuthor.toDomain() = News(
    id = news.id,
    title = news.title,
    text = news.text,
    imageUrl = news.imageUrl,
    author = author.toDomain(),
    likesCount = news.likesCount,
    createdAt = LocalDateTime.parse(news.createdAt)
)

fun NewsDto.toDomain() = News(
    id = id,
    title = title,
    text = text,
    imageUrl = imageUrl,
    author = author.toDomain(),
    likesCount = likesCount,
    createdAt = LocalDateTime.parse(createdAt)
)

fun CommentDto.toEntity(newsId: Long) = CommentEntity(
    id = id,
    newsId = newsId,
    text = text,
    authorId = author.id,
    authorFullName = author.fullName,
    authorEmail = author.email,
    authorProfilePicture = author.profilePictureUrl,
    createdAt = createdAt
)

fun CommentDto.toDomain() = Comment(
    id = id,
    text = text,
    author = author.toDomain(),
    createdAt = LocalDateTime.parse(createdAt)
)

fun CommentEntity.toDomain() = Comment(
    id = id,
    text = text,
    author = User(authorId, authorEmail, authorFullName, authorProfilePicture),
    createdAt = LocalDateTime.parse(createdAt)
)

fun UserDto.toLikeEntity(newsId: Long) = LikeEntity(
    newsId = newsId,
    userId = id,
    userFullName = fullName,
    userEmail = email,
    userProfilePicture = profilePictureUrl
)

fun LikeEntity.toDomain() = User(userId, userEmail, userFullName, userProfilePicture)
