package com.example.habiticaagain.data.dataremote.modelsRemote.user

import com.google.gson.JsonObject


data class UserTaskPreferences(
    val activeFilter: JsonObject,
    val groupByChallenge: Boolean,
    val confirmScoreNotes: Boolean,
    val mirrorGroupTasks: List<String>,
)
