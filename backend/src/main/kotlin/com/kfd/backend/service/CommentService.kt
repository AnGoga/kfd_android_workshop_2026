package com.kfd.backend.service

import com.kfd.backend.dto.CommentResponse
import com.kfd.backend.entity.Comment
import com.kfd.backend.entity.News
import com.kfd.backend.entity.User
import com.kfd.backend.repository.CommentRepository
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service

@Service
class CommentService(private val commentRepository: CommentRepository) {

    fun getComments(news: News, pageable: Pageable): Page<CommentResponse> =
        commentRepository.findByNewsOrderByCreatedAtAsc(news, pageable).map { it.toResponse() }

    fun addComment(text: String, news: News, author: User): CommentResponse =
        commentRepository.save(Comment(text = text, author = author, news = news)).toResponse()

    private fun Comment.toResponse() = CommentResponse(
        id = id,
        text = text,
        author = author.toResponse(),
        createdAt = createdAt
    )
}
