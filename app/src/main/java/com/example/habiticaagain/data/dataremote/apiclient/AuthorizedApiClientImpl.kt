package com.example.habiticaagain.data.dataremote.apiclient

import com.example.habiticaagain.application.di.LoggedApi
import com.example.habiticaagain.data.dataremote.ApiService
import com.example.habiticaagain.data.dataremote.modelsRemote.content.ContentResult
import com.example.habiticaagain.data.dataremote.modelsRemote.user.User
import com.google.gson.JsonObject
import javax.inject.Inject
import javax.inject.Singleton


@Singleton
class AuthorizedApiClientImpl @Inject constructor(
    notificationsManager: NotificationsManager,
    @param:LoggedApi   private val apiService: ApiService
) : ApiClientBase(
    notificationsManager
), AuthorizedApiClient
{

    override suspend fun retrieveUser(): User? {
        return process { apiService.getUser() }
    }

    override suspend fun getContent(language: String): ContentResult? {
        return process { apiService.getContent(language) }
    }

    override suspend fun getContent2(): JsonObject? {
        return process { apiService.getContent2() }
    }
}