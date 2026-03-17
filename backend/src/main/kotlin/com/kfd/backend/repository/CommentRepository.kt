package com.kfd.backend.repository

import com.kfd.backend.entity.Comment
import com.kfd.backend.entity.News
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.JpaRepository

interface CommentRepository : JpaRepository<Comment, Long> {
    fun findByNewsOrderByCreatedAtAsc(news: News, pageable: Pageable): Page<Comment>
}
