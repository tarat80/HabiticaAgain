package com.example.habiticaagain.data.dataremote.apiclient

import com.example.habiticaagain.application.di.AuthRegisterApi
import com.example.habiticaagain.data.dataremote.ApiService
import com.example.habiticaagain.data.dataremote.UserAuthResponse
import com.example.habiticaagain.data.dataremote.auth.UserAuth
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LoginApiClientImpl @Inject constructor(
    notificationsManager: NotificationsManager,
    @param:AuthRegisterApi   private val apiService: ApiService
) : ApiClientBase(
    notificationsManager
), LoginApiClient
{

    override suspend fun connectUser(
        username: String,
        password: String,
        confirmPassword: String,
        email: String
    ): UserAuthResponse? {
        val auth = UserAuth(
            username = username,
            password = password,
            confirmPassword = confirmPassword,
            email = email
        )
        return process { apiService.connectLocal(auth) }
    }
}
