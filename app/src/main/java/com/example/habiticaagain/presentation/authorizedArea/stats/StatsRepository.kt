package com.example.habiticaagain.presentation.authorizedArea.stats

interface StatsRepository {

    suspend fun getStats(): Statz
}