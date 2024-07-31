package com.example.habiticaagain.data.dataremote.modelsRemote.user

import com.google.gson.annotations.SerializedName


data class Outfit (
    val armor: String = "",
    val back: String = "",
    val body: String = "",
    val head: String = "",
    val shield: String = "",
    val weapon: String = "",
    @SerializedName("eyewear")
    val eyeWear: String = "",
    val headAccessory: String = ""
)
