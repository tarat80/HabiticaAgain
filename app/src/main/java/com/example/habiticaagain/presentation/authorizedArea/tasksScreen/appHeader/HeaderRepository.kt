package com.example.habiticaagain.presentation.authorizedArea.tasksScreen.appHeader

import kotlinx.coroutines.flow.Flow

interface HeaderRepository {

    suspend fun getHeaderStats() : Flow<Cargo>
}