package com.example.habiticaagain.data.cashingRepository

import com.example.habiticaagain.data.dataremote.apiclient.AuthorizedApiClient
import com.example.habiticaagain.data.dataremote.modelsRemote.user.retrieveEquip
import com.example.habiticaagain.data.dataremote.modelsRemote.user.retrieveOwned
import com.example.habiticaagain.data.localdatabase.CashingContentDao
import com.example.habiticaagain.data.localdatabase.CashingUserDao
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CashingRepositoryImpl @Inject constructor(
    private val apiClient: AuthorizedApiClient,
    private val cashingContent: CashingContentDao,
    private val cashingUser: CashingUserDao
) : CashingRepository {

    override suspend fun cashContent(language: String) {
        apiClient.getContent(language)?.let {
          it.place(cashingContent)
        }
    }

    override suspend fun cashUser() {
        apiClient.retrieveUser()?.let {
            cashingUser.insertUser(it.convertTo())
            cashingUser.insertOwned(it.retrieveOwned())
            cashingUser.insertEquip(it.retrieveEquip())
        }
    }
}