package com.example.habiticaagain.presentation.authorizedArea.tasksScreen.appHeader

import android.util.Log
import com.example.habiticaagain.data.dataremote.apiclient.ApiClient
import com.example.habiticaagain.data.localdatabase.InventoryDao
import com.example.habiticaagain.data.localdatabase.UserDao
import com.example.habiticaagain.data.dataremote.modelsRemote.user.retrieveEggs
import com.example.habiticaagain.data.dataremote.modelsRemote.user.retrieveFood
import com.example.habiticaagain.data.dataremote.modelsRemote.user.retrieveHatchingPotions
import com.example.habiticaagain.data.dataremote.modelsRemote.user.retrieveQuests
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class HeaderRepositoryImpl @Inject constructor(
    private val apiClient: ApiClient,
    private val userDao: UserDao,
    private val inventoryDao: InventoryDao
) : HeaderRepository{

    override suspend fun loadUserRemoteToDb(): Flow<Cargo> = flow {
        emit(Cargo.Loading(isLoading = true))
        apiClient.retrieveUser()?.let {
            userDao.insertUser(it.convertTo())
            inventoryDao.insertEggs(it.retrieveEggs())
            inventoryDao.insertFood(it.retrieveFood())
            inventoryDao.insertQuests(it.retrieveQuests())
            inventoryDao.insertHatchPot(it.retrieveHatchingPotions())
        } ?: emit(Cargo.BlankResult)
        emit(Cargo.Loading(isLoading = false))
    }

    override suspend fun loadUserFromDb(id: String)= flow {
        userDao.getUser(id).collect {
             it?.let { emit(Cargo.Success(it)) } ?: emit(Cargo.BlankResult)
        }
    }
}