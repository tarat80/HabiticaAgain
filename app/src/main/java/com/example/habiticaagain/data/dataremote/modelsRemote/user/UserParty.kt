package com.example.habiticaagain.data.dataremote.modelsRemote.user

import com.google.gson.annotations.SerializedName

import java.util.Date


data class UserParty(
    @SerializedName("_id")
    val id: String = "",
    @SerializedName("quest")
    val questUserRemote: com.example.habiticaagain.data.dataremote.modelsRemote.user.QuestUserRemote? = null,
    val seeking: Date? = null,
    @SerializedName("order")
    val partyOrder: String? = null, // Order to display ppl
    val orderAscending: String? = null // Order type
)
