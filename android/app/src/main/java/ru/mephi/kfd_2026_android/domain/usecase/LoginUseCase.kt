package ru.mephi.kfd_2026_android.domain.usecase

import ru.mephi.kfd_2026_android.domain.common.Result
import ru.mephi.kfd_2026_android.domain.repository.AuthRepository

class LoginUseCase(private val authRepository: AuthRepository) {
    suspend operator fun invoke(email: String, password: String): Result<Unit> {
        if (email.isBlank()) return Result.Error("Введите эл. почту")
        if (password.isBlank()) return Result.Error("Введите пароль")
        return authRepository.login(email.trim(), password)
    }
}
