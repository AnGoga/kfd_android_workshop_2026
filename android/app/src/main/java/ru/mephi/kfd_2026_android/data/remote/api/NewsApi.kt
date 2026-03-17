package ru.mephi.kfd_2026_android.data.remote.api

import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Part
import retrofit2.http.Path
import retrofit2.http.Query
import ru.mephi.kfd_2026_android.data.remote.dto.CommentDto
import ru.mephi.kfd_2026_android.data.remote.dto.NewsDto
import ru.mephi.kfd_2026_android.data.remote.dto.PageDto
import ru.mephi.kfd_2026_android.data.remote.dto.UserDto

interface NewsApi {
    @GET("api/news")
    suspend fun getNews(
        @Query("page") page: Int,
        @Query("size") size: Int
    ): PageDto<NewsDto>

    @GET("api/news/{id}")
    suspend fun getNewsById(@Path("id") id: Long): NewsDto

    @Multipart
    @POST("api/news")
    suspend fun createNews(
        @Part("title") title: RequestBody,
        @Part("text") text: RequestBody,
        @Part image: MultipartBody.Part?
    ): NewsDto

    @Multipart
    @PUT("api/news/{id}")
    suspend fun updateNews(
        @Path("id") id: Long,
        @Part("title") title: RequestBody,
        @Part("text") text: RequestBody,
        @Part image: MultipartBody.Part?
    ): NewsDto

    @DELETE("api/news/{id}")
    suspend fun deleteNews(@Path("id") id: Long)

    @POST("api/news/{id}/like")
    suspend fun toggleLike(@Path("id") id: Long): Map<String, Boolean>

    @GET("api/news/{id}/likes")
    suspend fun getLikes(@Path("id") id: Long): List<UserDto>

    @GET("api/news/{id}/comments")
    suspend fun getComments(
        @Path("id") id: Long,
        @Query("page") page: Int,
        @Query("size") size: Int
    ): PageDto<CommentDto>

    @Multipart
    @POST("api/news/{id}/comments")
    suspend fun addComment(
        @Path("id") id: Long,
        @Part("text") text: RequestBody
    ): CommentDto
}
