package com.example.habiticaagain.presentation.authorizedArea.tasksScreen.appHeader

import com.example.habiticaagain.data.localdatabase.UserFromBase
import kotlinx.coroutines.flow.Flow

interface HeaderRepository {

    suspend fun loadUserRemoteToDb() : Flow<Cargo>

    suspend fun loadUserFromDb(id : String) : Flow<Cargo>
}