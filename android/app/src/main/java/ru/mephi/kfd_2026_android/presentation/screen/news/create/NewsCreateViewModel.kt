package ru.mephi.kfd_2026_android.presentation.screen.news.create

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.mephi.kfd_2026_android.domain.common.Result
import ru.mephi.kfd_2026_android.domain.repository.NewsRepository

data class NewsCreateUiState(
    val title: String = "",
    val text: String = "",
    val imageUri: Uri? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val success: Boolean = false
)

class NewsCreateViewModel(
    private val editNewsId: Long?,
    private val newsRepository: NewsRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(NewsCreateUiState())
    val uiState = _uiState.asStateFlow()

    init {
        if (editNewsId != null) loadForEdit(editNewsId)
    }

    private fun loadForEdit(id: Long) {
        viewModelScope.launch {
            newsRepository.getNewsById(id).collect { result ->
                if (result is Result.Success) {
                    _uiState.update {
                        it.copy(title = result.data.title, text = result.data.text)
                    }
                }
            }
        }
    }

    fun onTitleChange(value: String) = _uiState.update { it.copy(title = value) }
    fun onTextChange(value: String) = _uiState.update { it.copy(text = value) }
    fun onImageSelected(uri: Uri?) = _uiState.update { it.copy(imageUri = uri) }

    fun submit() {
        val state = _uiState.value
        if (state.title.isBlank() || state.text.isBlank()) {
            _uiState.update { it.copy(error = "Заголовок и текст обязательны") }
            return
        }
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            val result = if (editNewsId != null) {
                newsRepository.updateNews(editNewsId, state.title, state.text, state.imageUri)
            } else {
                newsRepository.createNews(state.title, state.text, state.imageUri)
            }
            when (result) {
                is Result.Success -> _uiState.update { it.copy(isLoading = false, success = true) }
                is Result.Error -> _uiState.update { it.copy(isLoading = false, error = result.message) }
                is Result.Loading -> {}
            }
        }
    }
}
