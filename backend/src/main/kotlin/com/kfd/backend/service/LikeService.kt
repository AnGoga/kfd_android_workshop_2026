package com.kfd.backend.service

import com.kfd.backend.dto.UserResponse
import com.kfd.backend.entity.Like
import com.kfd.backend.entity.News
import com.kfd.backend.entity.User
import com.kfd.backend.repository.LikeRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class LikeService(private val likeRepository: LikeRepository) {

    @Transactional
    fun toggleLike(news: News, user: User): Boolean {
        val existing = likeRepository.findByUserAndNews(user, news)
        return if (existing.isPresent) {
            likeRepository.delete(existing.get())
            false
        } else {
            likeRepository.save(Like(user = user, news = news))
            true
        }
    }

    fun getLikes(news: News): List<UserResponse> =
        likeRepository.findByNews(news).map { it.user.toResponse() }
}
