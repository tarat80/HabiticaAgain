package com.example.habiticaagain.data.dataremote.modelsRemote.user

import com.google.gson.annotations.SerializedName



data class Stats(
    @SerializedName("con")
    val constitution: Int,
    @SerializedName("str")
    val strength: Int,
    @SerializedName("per")
    val per: Int,
    @SerializedName("int")
    val intelligence: Int,
    val points: Int,
    val lvl: Int,
    @SerializedName("class")
    val habitClass: String,
    val gp: Double,
    val exp: Double,
    val mp: Double,
    val hp: Double,
    val toNextLevel: Int,
    val maxHealth: Int,
    val maxMP: Int
)
