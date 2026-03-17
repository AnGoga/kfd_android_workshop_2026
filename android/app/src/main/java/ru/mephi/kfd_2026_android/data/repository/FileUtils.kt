package ru.mephi.kfd_2026_android.data.repository

import android.content.Context
import android.net.Uri
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.toRequestBody

fun Uri.toMultipartPart(context: Context, partName: String): MultipartBody.Part {
    val contentResolver = context.contentResolver
    val mimeType = contentResolver.getType(this) ?: "image/*"
    val bytes = contentResolver.openInputStream(this)!!.use { it.readBytes() }
    val requestBody = bytes.toRequestBody(mimeType.toMediaType())
    return MultipartBody.Part.createFormData(partName, "file", requestBody)
}
