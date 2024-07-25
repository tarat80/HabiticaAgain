package com.example.habiticaagain.domain.models

import com.google.gson.annotations.SerializedName
import java.util.Date



data class User (
    @SerializedName("_id")
    val id: String = "",
    @SerializedName("_v")
    val versionNumber: Int = 0,
    @SerializedName("balance")
    val balance: Double = 0.toDouble(),
    @SerializedName("stats")
    val stats: Stats,
    val lastCron: Date? = null,
    val needsCron: Boolean = false,
    val loginIncentives: Int = 0,
    val streakCount: Int = 0,
    @SerializedName("profile")
    val profile: Profile,

)
