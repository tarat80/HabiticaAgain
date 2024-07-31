package com.example.habiticaagain.data.dataremote.modelsRemote.user




data class QuestProgress (
    val id: String? = null,
    val key: String? = null,
    val hp: Double = 0.0,
    val rage: Double = 0.0,
    val collectedItems: Int = 0,
    val collect: List<com.example.habiticaagain.data.dataremote.modelsRemote.user.QuestProgressCollect>? = null,
    val down: Float = 0.0f,
    val up: Float = 0.0f
)
