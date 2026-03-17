package ru.mephi.kfd_2026_android.domain.usecase

import android.net.Uri
import ru.mephi.kfd_2026_android.domain.common.Result
import ru.mephi.kfd_2026_android.domain.repository.AuthRepository

class RegisterUseCase(private val authRepository: AuthRepository) {
    suspend operator fun invoke(
        email: String,
        password: String,
        fullName: String,
        photoUri: Uri?
    ): Result<Unit> {
        if (email.isBlank()) return Result.Error("Введите эл. почту")
        if (password.length < 6) return Result.Error("Пароль должен содержать не менее 6 символов")
        if (fullName.isBlank()) return Result.Error("Введите ФИО")
        return authRepository.register(email.trim(), password, fullName.trim(), photoUri)
    }
}
