package com.example.habiticaagain.data.dataremote.modelsRemote.user

import com.google.gson.annotations.SerializedName



data class Stats(
    @SerializedName("buffs")
    val buffs : Buffs,
    @SerializedName("training")
    val training : Training,
    @SerializedName("hp")
    val hp: Double,
    @SerializedName("mp")
    val mp: Double,
    @SerializedName("exp")
    val exp: Double,
    @SerializedName("gp")
    val gp: Double,
    val lvl: Int,
    @SerializedName("class")
    val habitClass: String,
    val points: Int,
    @SerializedName("str")
    val strength: Int,
    @SerializedName("con")
    val constitution: Int,
    @SerializedName("int")
    val intelligence: Int,
    @SerializedName("per")
    val per: Int,
    val toNextLevel: Int,
    val maxHealth: Int,
    val maxMP: Int
)
