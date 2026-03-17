package ru.mephi.kfd_2026_android.presentation.screen.news.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.mephi.kfd_2026_android.domain.common.Result
import ru.mephi.kfd_2026_android.domain.model.News
import ru.mephi.kfd_2026_android.domain.repository.NewsRepository
import kotlin.concurrent.timer

data class NewsListUiState(
    val news: List<News> = emptyList(),
    val isLoading: Boolean = false,
    val isLoadingMore: Boolean = false,
    val error: String? = null,
    val endReached: Boolean = false
)

class NewsListViewModel(private val newsRepository: NewsRepository) : ViewModel() {

    private val pageSize = 10
    private var currentPage = 0
    private var loadJob: Job? = null

    private val _uiState = MutableStateFlow(NewsListUiState())
    val uiState = _uiState.asStateFlow()


    init {
        loadFirstPage()
    }

    fun loadFirstPage() {
        loadJob?.cancel()
        currentPage = 0
        _uiState.update { it.copy(isLoading = true, error = null, endReached = false) }
        loadJob = viewModelScope.launch {
            newsRepository.getNewsPage(0, pageSize).collect { result ->
                when (result) {
                    is Result.Success -> _uiState.update {
                        it.copy(
                            news = result.data,
                            isLoading = false,
                            endReached = result.data.size < pageSize
                        )
                    }
                    is Result.Error -> _uiState.update { it.copy(isLoading = false, error = result.message) }
                    is Result.Loading -> {}
                }
            }
        }
    }

    suspend fun refresh() {
        delay(2000)
        loadFirstPage()
        loadJob?.join()
    }

    fun loadNextPage() {
        if (_uiState.value.endReached || _uiState.value.isLoadingMore) return
        _uiState.update { it.copy(isLoadingMore = true) }
        val nextPage = ++currentPage
        viewModelScope.launch {
            newsRepository.getNewsPage(nextPage, pageSize).collect { result ->
                when (result) {
                    is Result.Success -> {
                        _uiState.update {
                            it.copy(
                                news = if (nextPage == 0) result.data else it.news + result.data,
                                isLoadingMore = false,
                                endReached = result.data.size < pageSize
                            )
                        }
                    }
                    is Result.Error -> _uiState.update { it.copy(isLoadingMore = false, error = result.message) }
                    is Result.Loading -> {}
                }
            }
        }
    }

    fun clearError() = _uiState.update { it.copy(error = null) }
}
