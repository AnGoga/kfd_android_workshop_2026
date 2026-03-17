package com.kfd.backend.controller

import com.kfd.backend.dto.CommentResponse
import com.kfd.backend.dto.NewsResponse
import com.kfd.backend.dto.UserResponse
import com.kfd.backend.service.AuthService
import com.kfd.backend.service.CommentService
import com.kfd.backend.service.LikeService
import com.kfd.backend.service.NewsService
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageRequest
import org.springframework.http.ResponseEntity
import org.springframework.security.core.Authentication
import org.springframework.web.bind.annotation.*
import org.springframework.web.multipart.MultipartFile

@RestController
@RequestMapping("/api/news")
class NewsController(
    private val newsService: NewsService,
    private val likeService: LikeService,
    private val commentService: CommentService,
    private val authService: AuthService
) {
    @GetMapping
    fun getAll(
        @RequestParam(defaultValue = "0") page: Int,
        @RequestParam(defaultValue = "10") size: Int
    ): ResponseEntity<Page<NewsResponse>> =
        ResponseEntity.ok(newsService.getAll(PageRequest.of(page, size)))

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): ResponseEntity<NewsResponse> =
        ResponseEntity.ok(newsService.getById(id))

    @PostMapping
    fun create(
        @RequestParam title: String,
        @RequestParam text: String,
        @RequestParam(required = false) image: MultipartFile?,
        auth: Authentication
    ): ResponseEntity<NewsResponse> {
        val user = authService.getUserByEmail(auth.name)
        return ResponseEntity.ok(newsService.create(title, text, image, user))
    }

    @PutMapping("/{id}")
    fun update(
        @PathVariable id: Long,
        @RequestParam title: String,
        @RequestParam text: String,
        @RequestParam(required = false) image: MultipartFile?
    ): ResponseEntity<NewsResponse> =
        ResponseEntity.ok(newsService.update(id, title, text, image))

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long): ResponseEntity<Void> {
        newsService.delete(id)
        return ResponseEntity.noContent().build()
    }

    @PostMapping("/{id}/like")
    fun toggleLike(@PathVariable id: Long, auth: Authentication): ResponseEntity<Map<String, Any>> {
        val user = authService.getUserByEmail(auth.name)
        val news = newsService.getNewsEntity(id)
        val liked = likeService.toggleLike(news, user)
        return ResponseEntity.ok(mapOf("liked" to liked))
    }

    @GetMapping("/{id}/likes")
    fun getLikes(@PathVariable id: Long): ResponseEntity<List<UserResponse>> {
        val news = newsService.getNewsEntity(id)
        return ResponseEntity.ok(likeService.getLikes(news))
    }

    @GetMapping("/{id}/comments")
    fun getComments(
        @PathVariable id: Long,
        @RequestParam(defaultValue = "0") page: Int,
        @RequestParam(defaultValue = "20") size: Int
    ): ResponseEntity<Page<CommentResponse>> {
        val news = newsService.getNewsEntity(id)
        return ResponseEntity.ok(commentService.getComments(news, PageRequest.of(page, size)))
    }

    @PostMapping("/{id}/comments")
    fun addComment(
        @PathVariable id: Long,
        @RequestParam text: String,
        auth: Authentication
    ): ResponseEntity<CommentResponse> {
        val user = authService.getUserByEmail(auth.name)
        val news = newsService.getNewsEntity(id)
        return ResponseEntity.ok(commentService.addComment(text, news, user))
    }
}
