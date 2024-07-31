package com.example.habiticaagain.data.dataremote.modelsRemote.user

import java.util.Date


data class Items(
    val eggs: Map<String, Int>? = null,
    val food: Map<String, Int>? = null,
    val hatchingPotions: Map<String, Int>? = null,
    val quests: Map<String, Int>? = null,
    val pets: Map<String, Int>? = null,
    val mounts: Map<String, Boolean?>? = null,
    val currentMount: String? = null,
    val currentPet: String? = null,
    val lastDropCount: Int = 0,
    val lastDropDate: Date? = null,
    val gear: com.example.habiticaagain.data.dataremote.modelsRemote.user.Gear? = null
)





