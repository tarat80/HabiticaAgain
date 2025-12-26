package com.example.habiticaagain.data.dataremote.modelsRemote.user

import com.google.gson.annotations.SerializedName


data class QuestUserRemote(
    val id: String? = null,
    val key: String = "",
    val active: Boolean = false,
    val leader: String? = null,
    @SerializedName("RSVPNeeded")
    val rsvpNeeded: Boolean = false,
    val members: List<QuestMember>? = null,
    val progress: QuestProgress? = null,
    val participants: List<Member>? = null,
    val rageStrikes: List<QuestRageStrike>? = null,
    val completed: String? = null,
    val activeRageStrikeNumber: Int=0
)
