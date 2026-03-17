package ru.mephi.kfd_2026_android.di

import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import ru.mephi.kfd_2026_android.data.local.datastore.TokenDataStore
import ru.mephi.kfd_2026_android.data.remote.api.AuthApi
import ru.mephi.kfd_2026_android.data.remote.api.NewsApi
import ru.mephi.kfd_2026_android.core.Constants
import ru.mephi.kfd_2026_android.data.remote.interceptor.AuthInterceptor

val networkModule = module {
    single {
        val tokenDataStore: TokenDataStore = get()
        AuthInterceptor { runBlocking { tokenDataStore.token.first() } }
    }

    single {
        OkHttpClient.Builder()
            .addInterceptor(get<AuthInterceptor>())
            .addInterceptor(HttpLoggingInterceptor().apply { level = HttpLoggingInterceptor.Level.BODY })
            .build()
    }

    single {
        Retrofit.Builder()
            .baseUrl("${Constants.BASE_URL}/")
            .client(get())
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    single { get<Retrofit>().create(AuthApi::class.java) }
    single { get<Retrofit>().create(NewsApi::class.java) }
}
