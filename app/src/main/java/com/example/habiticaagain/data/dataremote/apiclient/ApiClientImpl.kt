package com.example.habiticaagain.data.dataremote.apiclient

import android.util.Log
import com.example.habiticaagain.data.dataremote.ApiService
import com.example.habiticaagain.data.dataremote.ApiService.Companion.BASE_URL
import com.example.habiticaagain.data.dataremote.UserAuthResponse
import com.example.habiticaagain.data.dataremote.auth.UserAuth
import com.example.habiticaagain.data.dataremote.modelsRemote.ContentResult
import com.example.habiticaagain.data.dataremote.modelsRemote.user.User
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ApiClientImpl @Inject constructor(
    private val client: OkhttpWrapper,
    notificationsManager: NotificationsManager,
) : ApiClientBase(
    notificationsManager
) {

    private lateinit var apiService: ApiService

    override fun buildApi(isAuth: Boolean) {
        this.apiService = Retrofit
            .Builder()
            .baseUrl(BASE_URL)
            .client(client.getOkhttpClient(isAuth))
           .addConverterFactory(GsonConverterFactory.create())
           .build()
            .create()
    }

    override suspend fun connectUser(
        username: String,
        password: String,
    ): UserAuthResponse? {
        val auth = UserAuth(
            username = username,
            password = password
        )
        return process { apiService.connectLocal(auth) }
    }

    override suspend fun retrieveUser(): User? {
        return  process { apiService.getUser() }
    }

    override suspend fun getContent(language: String): ContentResult? {
        return process { apiService.getContent(language) }
    }
}
