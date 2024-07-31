package com.example.habiticaagain.data.dataremote.modelsRemote.user

import com.google.gson.annotations.SerializedName


data class Quest(
    val id: String? = null,
    val key: String = "",
    val active: Boolean = false,
    val leader: String? = null,
    @SerializedName("RSVPNeeded")
    val rsvpNeeded: Boolean = false,
    val members: List<com.example.habiticaagain.data.dataremote.modelsRemote.user.QuestMember>? = null,
    val progress: com.example.habiticaagain.data.dataremote.modelsRemote.user.QuestProgress? = null,
    val participants: List<com.example.habiticaagain.data.dataremote.modelsRemote.user.Member>? = null,
    val rageStrikes: List<com.example.habiticaagain.data.dataremote.modelsRemote.user.QuestRageStrike>? = null,
    val completed: String? = null,
    val activeRageStrikeNumber: Int=0
)
