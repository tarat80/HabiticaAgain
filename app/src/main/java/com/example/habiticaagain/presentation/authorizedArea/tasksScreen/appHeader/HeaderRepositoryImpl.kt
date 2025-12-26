package com.example.habiticaagain.presentation.authorizedArea.tasksScreen.appHeader

import com.example.habiticaagain.data.localdatabase.ReadingUserDao

import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class HeaderRepositoryImpl @Inject constructor(
    private val readingUserDao: ReadingUserDao
) : HeaderRepository{

    override suspend fun loadUserFromDb(id: String)= flow {
        readingUserDao.getUser(id).collect {
             it?.let { emit(Cargo.Success(it)) } ?: emit(Cargo.BlankResult)
        }
    }
}