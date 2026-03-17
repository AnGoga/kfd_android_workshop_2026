package com.kfd.backend.repository

import com.kfd.backend.entity.Like
import com.kfd.backend.entity.News
import com.kfd.backend.entity.User
import org.springframework.data.jpa.repository.JpaRepository
import java.util.Optional

interface LikeRepository : JpaRepository<Like, Long> {
    fun findByUserAndNews(user: User, news: News): Optional<Like>
    fun countByNews(news: News): Long
    fun findByNews(news: News): List<Like>
}
