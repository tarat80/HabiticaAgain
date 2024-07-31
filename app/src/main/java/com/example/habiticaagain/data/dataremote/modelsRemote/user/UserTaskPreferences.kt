package com.example.habiticaagain.data.dataremote.modelsRemote.user


data class UserTaskPreferences(
    val confirmScoreNotes: Boolean = false,
    val mirrorGroupTasks: List<String> = listOf(),
    val groupByChallenge: Boolean = false
)
