package ru.mephi.kfd_2026_android.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import ru.mephi.kfd_2026_android.data.local.db.dao.UserDao
import ru.mephi.kfd_2026_android.data.mapper.toDomain
import ru.mephi.kfd_2026_android.domain.common.Result
import ru.mephi.kfd_2026_android.domain.model.User
import ru.mephi.kfd_2026_android.domain.repository.UserRepository

class UserRepositoryImpl(
    private val userDao: UserDao
) : UserRepository {

    override fun getUserById(id: Long): Flow<Result<User>> = flow {
        val entity = userDao.getById(id)
        if (entity != null) {
            emit(Result.Success(entity.toDomain()))
        } else {
            emit(Result.Error("Пользователь не найден"))
        }
    }
}
