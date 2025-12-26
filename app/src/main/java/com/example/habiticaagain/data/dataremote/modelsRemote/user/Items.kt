package com.example.habiticaagain.data.dataremote.modelsRemote.user

import com.google.gson.JsonObject
import java.util.Date


data class Items(
    val gear: Gear,
    val special: JsonObject,
    val lastDrop: LastDrop,
    val currentPet: String,
    val currentMount: String,
    val pets: Map<String, Int>,
    val eggs: Map<String, Int>,
    val hatchingPotions: Map<String, Int>,
    val food: Map<String, Int>,
    val mounts: Map<String, Boolean?>,
    val quests: Map<String, Int>
)

data class LastDrop(
    val lastDropCount: Int ,
    val lastDropDate: Date?
)



