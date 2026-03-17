package ru.mephi.kfd_2026_android.di

import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module
import ru.mephi.kfd_2026_android.presentation.screen.auth.RegisterViewModel
import ru.mephi.kfd_2026_android.presentation.screen.auth.LoginViewModel
import ru.mephi.kfd_2026_android.presentation.screen.news.create.NewsCreateViewModel
import ru.mephi.kfd_2026_android.presentation.screen.news.detail.NewsDetailViewModel
import ru.mephi.kfd_2026_android.presentation.screen.news.list.NewsListViewModel
import ru.mephi.kfd_2026_android.presentation.screen.profile.ProfileViewModel

val viewModelModule = module {
    viewModel { RegisterViewModel(get()) }
    viewModel { LoginViewModel(get()) }
    viewModel { NewsListViewModel(get()) }
    viewModel { (newsId: Long) -> NewsDetailViewModel(newsId, get(), get(), get()) }
    viewModel { (newsId: Long?) -> NewsCreateViewModel(newsId, get()) }
    viewModel { ProfileViewModel(get(), get()) }
}
