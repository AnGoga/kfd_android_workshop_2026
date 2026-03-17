package com.kfd.backend.service

import com.kfd.backend.dto.NewsResponse
import com.kfd.backend.entity.News
import com.kfd.backend.entity.User
import com.kfd.backend.repository.LikeRepository
import com.kfd.backend.repository.NewsRepository
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.web.multipart.MultipartFile
import org.springframework.web.server.ResponseStatusException

@Service
class NewsService(
    private val newsRepository: NewsRepository,
    private val likeRepository: LikeRepository,
    private val fileService: FileService
) {
    fun getAll(pageable: Pageable): Page<NewsResponse> =
        newsRepository.findAll(pageable).map { it.toResponse() }

    fun getById(id: Long): NewsResponse = newsRepository.findById(id)
        .orElseThrow { ResponseStatusException(HttpStatus.NOT_FOUND, "News not found") }
        .toResponse()

    fun create(title: String, text: String, image: MultipartFile?, author: User): NewsResponse {
        val news = newsRepository.save(
            News(title = title, text = text, image = image?.let { fileService.save(it) }, author = author)
        )
        return news.toResponse()
    }

    fun update(id: Long, title: String, text: String, image: MultipartFile?): NewsResponse {
        val news = newsRepository.findById(id)
            .orElseThrow { ResponseStatusException(HttpStatus.NOT_FOUND, "News not found") }
        news.title = title
        news.text = text
        image?.let { news.image = fileService.save(it) }
        return newsRepository.save(news).toResponse()
    }

    fun delete(id: Long) {
        if (!newsRepository.existsById(id)) throw ResponseStatusException(HttpStatus.NOT_FOUND, "News not found")
        newsRepository.deleteById(id)
    }

    fun getNewsEntity(id: Long): News = newsRepository.findById(id)
        .orElseThrow { ResponseStatusException(HttpStatus.NOT_FOUND, "News not found") }

    private fun News.toResponse() = NewsResponse(
        id = id,
        title = title,
        text = text,
        imageUrl = image,
        author = author.toResponse(),
        likesCount = likeRepository.countByNews(this),
        createdAt = createdAt
    )
}
