package com.example.habiticaagain.data.cashingRepository

interface CashingRepository {

    suspend fun cashContent(language : String)

    suspend fun cashUser()
}