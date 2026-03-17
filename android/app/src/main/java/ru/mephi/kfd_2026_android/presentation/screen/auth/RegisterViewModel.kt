package ru.mephi.kfd_2026_android.presentation.screen.auth

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import okhttp3.Dispatcher
import ru.mephi.kfd_2026_android.domain.common.Result
import ru.mephi.kfd_2026_android.domain.repository.AuthRepository

data class AuthUiState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val success: Boolean = false
)

class RegisterViewModel(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState = _uiState.asStateFlow()

    val fullNameError = MutableStateFlow<String?>(null)
    val emailError = MutableStateFlow<String?>(null)
    val passwordError = MutableStateFlow<String?>(null)

    fun register(email: String, password: String, fullName: String, photoUri: Uri?) {
        fullNameError.value = if (fullName.isBlank()) "Введите ФИО" else null
        emailError.value = if (email.isBlank()) "Введите эл. почту" else null
        passwordError.value = if (password.length < 6) "Минимум 6 символов" else null

        if (fullNameError.value != null || emailError.value != null || passwordError.value != null) return

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            when (val result = authRepository.register(email.trim(), password, fullName.trim(), photoUri)) {
                is Result.Success -> _uiState.update { it.copy(isLoading = false, success = true) }
                is Result.Error -> _uiState.update { it.copy(isLoading = false, error = result.message) }
                is Result.Loading -> {}
            }
        }
    }
}
