package com.example.habiticaagain.data.dataremote.modelsRemote.user

data class UsrNotification(
    val type: String,
    val data : UserDataa,
    val seen: Boolean,
    val id: String
)
