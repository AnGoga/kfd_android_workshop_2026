package ru.mephi.kfd_2026_android.data.remote.api

import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.http.Body
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part
import ru.mephi.kfd_2026_android.data.remote.dto.AuthResponse
import ru.mephi.kfd_2026_android.data.remote.dto.LoginRequest

interface AuthApi {
    @POST("api/auth/login")
    suspend fun login(@Body request: LoginRequest): AuthResponse

    @Multipart
    @POST("api/auth/register")
    suspend fun register(
        @Part("email") email: RequestBody,
        @Part("password") password: RequestBody,
        @Part("fullName") fullName: RequestBody,
        @Part profilePicture: MultipartBody.Part?
    ): AuthResponse
}
