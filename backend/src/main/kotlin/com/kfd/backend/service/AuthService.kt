package com.kfd.backend.service

import com.kfd.backend.dto.AuthResponse
import com.kfd.backend.dto.LoginRequest
import com.kfd.backend.dto.UserResponse
import com.kfd.backend.entity.User
import com.kfd.backend.repository.UserRepository
import com.kfd.backend.security.JwtUtil
import org.springframework.http.HttpStatus
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import org.springframework.web.multipart.MultipartFile
import org.springframework.web.server.ResponseStatusException

@Service
class AuthService(
    private val userRepository: UserRepository,
    private val passwordEncoder: PasswordEncoder,
    private val jwtUtil: JwtUtil,
    private val fileService: FileService
) {
    fun register(email: String, password: String, fullName: String, profilePicture: MultipartFile?): AuthResponse {
        if (userRepository.existsByEmail(email)) {
            throw ResponseStatusException(HttpStatus.CONFLICT, "Email already in use")
        }
        val picturePath = profilePicture?.let { fileService.save(it) }
        val user = userRepository.save(
            User(
                email = email,
                password = passwordEncoder.encode(password),
                fullName = fullName,
                profilePicture = picturePath
            )
        )
        return AuthResponse(jwtUtil.generateToken(user.email), user.toResponse())
    }

    fun login(request: LoginRequest): AuthResponse {
        val user = userRepository.findByEmail(request.email)
            .orElseThrow { ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials") }
        if (!passwordEncoder.matches(request.password, user.password)) {
            throw ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials")
        }
        return AuthResponse(jwtUtil.generateToken(user.email), user.toResponse())
    }

    fun getUserByEmail(email: String): User = userRepository.findByEmail(email)
        .orElseThrow { ResponseStatusException(HttpStatus.NOT_FOUND, "User not found") }
}

fun User.toResponse() = UserResponse(
    id = id,
    email = email,
    fullName = fullName,
    profilePictureUrl = profilePicture
)
