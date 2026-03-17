package ru.mephi.kfd_2026_android.di

import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module
import ru.mephi.kfd_2026_android.data.repository.AuthRepositoryImpl
import ru.mephi.kfd_2026_android.data.repository.CommentRepositoryImpl
import ru.mephi.kfd_2026_android.data.repository.LikeRepositoryImpl
import ru.mephi.kfd_2026_android.data.repository.NewsRepositoryImpl
import ru.mephi.kfd_2026_android.data.repository.UserRepositoryImpl
import ru.mephi.kfd_2026_android.domain.repository.AuthRepository
import ru.mephi.kfd_2026_android.domain.repository.CommentRepository
import ru.mephi.kfd_2026_android.domain.repository.LikeRepository
import ru.mephi.kfd_2026_android.domain.repository.NewsRepository
import ru.mephi.kfd_2026_android.domain.repository.UserRepository
import ru.mephi.kfd_2026_android.domain.usecase.LoginUseCase
import ru.mephi.kfd_2026_android.domain.usecase.RegisterUseCase

val appModule = module {
    single<AuthRepository> { AuthRepositoryImpl(get(), get(), get(), androidContext()) }
    single<NewsRepository> { NewsRepositoryImpl(get(), get(), get(), androidContext()) }
    single<CommentRepository> { CommentRepositoryImpl(get(), get()) }
    single<LikeRepository> { LikeRepositoryImpl(get(), get()) }
    single<UserRepository> { UserRepositoryImpl(get()) }

    factory { LoginUseCase(get()) }
    factory { RegisterUseCase(get()) }
}
