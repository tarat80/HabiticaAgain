package com.example.habiticaagain.data.dataremote.modelsRemote.user

data class Inbox(
    val optOut: Boolean = false,
    val blocks: List<String> = listOf(),
    val newMessages: Int = 0,
    val hasUserSeenInbox: Boolean = false
)
