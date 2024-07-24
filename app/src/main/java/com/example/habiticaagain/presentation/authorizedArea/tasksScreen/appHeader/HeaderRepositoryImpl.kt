package com.example.habiticaagain.presentation.authorizedArea.tasksScreen.appHeader

import com.example.habiticaagain.data.dataremote.apiclient.ApiClient
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class HeaderRepositoryImpl @Inject constructor(
    private val apiClient: ApiClient
) : HeaderRepository{


    override suspend fun getHeaderStats(): Flow<Cargo> = flow {
        emit(Cargo.Loading(isLoading = true))
        apiClient.retrieveUser()?.let {
            emit(Cargo.Success(it))
        } ?: emit(Cargo.BlankResult)
        emit(Cargo.Loading(isLoading = false))
    }
}