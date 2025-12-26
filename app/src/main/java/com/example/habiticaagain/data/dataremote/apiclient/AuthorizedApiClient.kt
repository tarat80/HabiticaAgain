package com.example.habiticaagain.data.dataremote.apiclient

import com.example.habiticaagain.data.dataremote.modelsRemote.content.ContentResult
import com.example.habiticaagain.data.dataremote.modelsRemote.user.User
import com.google.gson.JsonObject

interface AuthorizedApiClient {
    suspend fun retrieveUser() : User?

    suspend fun getContent(language: String): ContentResult?

    suspend fun getContent2(): JsonObject?
}