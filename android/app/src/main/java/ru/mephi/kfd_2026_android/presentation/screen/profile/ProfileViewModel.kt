package ru.mephi.kfd_2026_android.presentation.screen.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.mephi.kfd_2026_android.domain.model.User
import ru.mephi.kfd_2026_android.domain.repository.AuthRepository
import ru.mephi.kfd_2026_android.domain.repository.NewsRepository

data class ProfileUiState(
    val user: User? = null,
    val isLoading: Boolean = false
)

class ProfileViewModel(
    private val authRepository: AuthRepository,
    private val newsRepository: NewsRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            authRepository.getCurrentUser().collect { user ->
                _uiState.update { it.copy(user = user) }
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            authRepository.logout()
        }
    }
}
