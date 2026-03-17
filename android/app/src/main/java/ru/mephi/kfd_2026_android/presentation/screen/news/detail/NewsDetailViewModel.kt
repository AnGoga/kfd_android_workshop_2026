package ru.mephi.kfd_2026_android.presentation.screen.news.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.mephi.kfd_2026_android.domain.common.Result
import ru.mephi.kfd_2026_android.domain.model.Comment
import ru.mephi.kfd_2026_android.domain.model.News
import ru.mephi.kfd_2026_android.domain.model.User
import ru.mephi.kfd_2026_android.domain.repository.CommentRepository
import ru.mephi.kfd_2026_android.domain.repository.LikeRepository
import ru.mephi.kfd_2026_android.domain.repository.NewsRepository

data class NewsDetailUiState(
    val news: News? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val likes: List<User> = emptyList(),
    val isLikeLoading: Boolean = false,
    val comments: List<Comment> = emptyList(),
    val isCommentsLoading: Boolean = false,
    val commentText: String = "",
    val isAddingComment: Boolean = false
)

class NewsDetailViewModel(
    private val newsId: Long,
    private val newsRepository: NewsRepository,
    private val likeRepository: LikeRepository,
    private val commentRepository: CommentRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(NewsDetailUiState())
    val uiState = _uiState.asStateFlow()

    init {
        loadNews()
        loadLikes()
        loadComments()
    }

    private fun loadNews() {
        viewModelScope.launch {
            newsRepository.getNewsById(newsId).collect { result ->
                when (result) {
                    is Result.Success -> _uiState.update { it.copy(news = result.data, isLoading = false) }
                    is Result.Error -> _uiState.update { it.copy(isLoading = false, error = result.message) }
                    is Result.Loading -> _uiState.update { it.copy(isLoading = true) }
                }
            }
        }
    }

    private fun loadLikes() {
        viewModelScope.launch {
            likeRepository.getLikes(newsId).collect { result ->
                if (result is Result.Success) _uiState.update { it.copy(likes = result.data) }
            }
        }
    }

    private fun loadComments() {
        viewModelScope.launch {
            _uiState.update { it.copy(isCommentsLoading = true) }
            commentRepository.getComments(newsId).collect { result ->
                when (result) {
                    is Result.Success -> _uiState.update {
                        it.copy(comments = result.data, isCommentsLoading = false)
                    }
                    is Result.Error -> _uiState.update {
                        it.copy(isCommentsLoading = false, error = result.message)
                    }
                    is Result.Loading -> {}
                }
            }
        }
    }

    fun toggleLike() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLikeLoading = true) }
            when (val result = likeRepository.toggleLike(newsId)) {
                is Result.Success -> {
                    loadLikes()
                    loadNews()
                    _uiState.update { it.copy(isLikeLoading = false) }
                }
                is Result.Error -> _uiState.update { it.copy(isLikeLoading = false, error = result.message) }
                is Result.Loading -> {}
            }
        }
    }

    fun onCommentTextChange(text: String) = _uiState.update { it.copy(commentText = text) }

    fun addComment() {
        val text = _uiState.value.commentText.trim()
        if (text.isBlank()) return
        viewModelScope.launch {
            _uiState.update { it.copy(isAddingComment = true) }
            when (val result = commentRepository.addComment(newsId, text)) {
                is Result.Success -> {
                    _uiState.update { it.copy(isAddingComment = false, commentText = "") }
                    loadComments()
                }
                is Result.Error -> _uiState.update { it.copy(isAddingComment = false, error = result.message) }
                is Result.Loading -> {}
            }
        }
    }

    fun clearError() = _uiState.update { it.copy(error = null) }
}
