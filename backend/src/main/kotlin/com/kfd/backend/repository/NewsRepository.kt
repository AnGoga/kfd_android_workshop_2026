package com.kfd.backend.repository

import com.kfd.backend.entity.News
import org.springframework.data.jpa.repository.JpaRepository

interface NewsRepository : JpaRepository<News, Long>
