package com.example.habiticaagain.data.dataremote.modelsRemote.user

import com.google.gson.JsonObject

data class Inbox(
    val newMessages: Int,
    val optOut: Boolean,
    val blocks: List<String>,
    val messages: JsonObject
)
