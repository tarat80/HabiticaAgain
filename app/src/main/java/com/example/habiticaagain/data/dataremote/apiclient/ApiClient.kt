package com.example.habiticaagain.data.dataremote.apiclient

import com.example.habiticaagain.data.dataremote.UserAuthResponse
import com.example.habiticaagain.data.dataremote.modelsRemote.ContentResult
import com.example.habiticaagain.data.dataremote.modelsRemote.user.User

interface ApiClient {

    fun buildApi(isAuth: Boolean)

    suspend fun connectUser(
        username: String,
        password: String,
    ): UserAuthResponse?

    suspend fun retrieveUser() : User?

    suspend fun getContent(language: String): ContentResult?
}
