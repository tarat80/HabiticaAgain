package com.example.habiticaagain.data.dataremote.modelsRemote.habitsdailiestodos

import com.google.gson.annotations.SerializedName
import java.util.Date

data class Task (
    @SerializedName("_id")
    val id: String? = null,
    val ownerID: String = "",
    val priority: Float = 0.0f,
    val text: String = "",
    val notes: String? = null,
    val typeValue: String? = null,
    val challengeID: String? = null,
    val challengeBroken: String? = null,
    val dateCreated: Date? = null,
    val position: Int = 0
)










