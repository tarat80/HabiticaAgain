package com.example.habiticaagain.data.dataremote.modelsRemote.user


import com.google.gson.annotations.SerializedName

data class Achievement(
    @SerializedName("quests")
    val questAchievements: Map<String, Int> = mapOf(),

    @SerializedName("challenges")
    val challengeAchievements: List<String> = listOf(),

    val listAch: Map<String,Any> = mapOf()
)
