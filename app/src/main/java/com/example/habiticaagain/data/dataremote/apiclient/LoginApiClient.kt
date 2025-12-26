package com.example.habiticaagain.data.dataremote.apiclient

import com.example.habiticaagain.data.dataremote.UserAuthResponse
import com.example.habiticaagain.data.dataremote.modelsRemote.content.ContentResult
import com.example.habiticaagain.data.dataremote.modelsRemote.user.User
import com.google.gson.JsonObject

interface LoginApiClient {

    suspend fun connectUser(
        username: String,
        password: String,
        confirmPassword : String,
        email : String
    ): UserAuthResponse?


}
