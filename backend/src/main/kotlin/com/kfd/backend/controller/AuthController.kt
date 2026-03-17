package com.kfd.backend.controller

import com.kfd.backend.dto.AuthResponse
import com.kfd.backend.dto.LoginRequest
import com.kfd.backend.service.AuthService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import org.springframework.web.multipart.MultipartFile

@RestController
@RequestMapping("/api/auth")
class AuthController(private val authService: AuthService) {

    @PostMapping("/register")
    fun register(
        @RequestParam email: String,
        @RequestParam password: String,
        @RequestParam fullName: String,
        @RequestParam(required = false) profilePicture: MultipartFile?
    ): ResponseEntity<AuthResponse> = ResponseEntity.ok(
        authService.register(email, password, fullName, profilePicture)
    )

    @PostMapping("/login")
    fun login(@RequestBody request: LoginRequest): ResponseEntity<AuthResponse> =
        ResponseEntity.ok(authService.login(request))
}
