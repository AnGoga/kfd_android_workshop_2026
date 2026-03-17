package ru.mephi.kfd_2026_android.di

import androidx.room.Room
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module
import ru.mephi.kfd_2026_android.data.local.datastore.TokenDataStore
import ru.mephi.kfd_2026_android.data.local.db.AppDatabase

val databaseModule = module {
    single { TokenDataStore(androidContext()) }

    single {
        Room.databaseBuilder(androidContext(), AppDatabase::class.java, "app_db")
            .fallbackToDestructiveMigration(true)
            .build()
    }

    single { get<AppDatabase>().newsDao() }
    single { get<AppDatabase>().userDao() }
    single { get<AppDatabase>().likeDao() }
    single { get<AppDatabase>().commentDao() }
    single { get<AppDatabase>().remoteKeysDao() }
}
