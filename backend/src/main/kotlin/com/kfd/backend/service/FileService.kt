package com.kfd.backend.service

import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service
import org.springframework.web.multipart.MultipartFile
import java.nio.file.Files
import java.nio.file.Paths
import java.util.UUID

@Service
class FileService {
    @Value("\${uploads.dir}")
    private lateinit var uploadsDir: String

    fun save(file: MultipartFile): String {
        val dir = Paths.get(uploadsDir)
        if (!Files.exists(dir)) Files.createDirectories(dir)
        val ext = file.originalFilename?.substringAfterLast('.', "") ?: ""
        val filename = if (ext.isNotEmpty()) "${UUID.randomUUID()}.$ext" else UUID.randomUUID().toString()
        Files.copy(file.inputStream, dir.resolve(filename))
        return "/uploads/$filename"
    }
}
