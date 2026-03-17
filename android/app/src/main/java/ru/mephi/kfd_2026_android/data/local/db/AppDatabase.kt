package ru.mephi.kfd_2026_android.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import ru.mephi.kfd_2026_android.data.local.db.dao.CommentDao
import ru.mephi.kfd_2026_android.data.local.db.dao.LikeDao
import ru.mephi.kfd_2026_android.data.local.db.dao.NewsDao
import ru.mephi.kfd_2026_android.data.local.db.dao.RemoteKeysDao
import ru.mephi.kfd_2026_android.data.local.db.dao.UserDao
import ru.mephi.kfd_2026_android.data.local.db.entity.CommentEntity
import ru.mephi.kfd_2026_android.data.local.db.entity.LikeEntity
import ru.mephi.kfd_2026_android.data.local.db.entity.NewsEntity
import ru.mephi.kfd_2026_android.data.local.db.entity.RemoteKeysEntity
import ru.mephi.kfd_2026_android.data.local.db.entity.UserEntity

@Database(
    entities = [
        NewsEntity::class,
        UserEntity::class,
        LikeEntity::class,
        CommentEntity::class,
        RemoteKeysEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun newsDao(): NewsDao
    abstract fun userDao(): UserDao
    abstract fun likeDao(): LikeDao
    abstract fun commentDao(): CommentDao
    abstract fun remoteKeysDao(): RemoteKeysDao
}
