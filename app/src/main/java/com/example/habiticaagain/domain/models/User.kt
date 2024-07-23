package com.example.habiticaagain.domain.models

import com.google.gson.annotations.SerializedName
import java.util.Date



class User (
    @SerializedName("_id")
    var id: String = "",
    @SerializedName("_v")
    var versionNumber: Int = 0,
    var balance: Double = 0.toDouble(),
    var lastCron: Date? = null,
    var needsCron: Boolean = false,
    var loginIncentives: Int = 0,
    var streakCount: Int = 0,
    var stats: Stats
)
