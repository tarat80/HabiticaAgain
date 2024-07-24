package com.example.habiticaagain.presentation.authorizedArea.tasksScreen.appHeader

data class HeaderState(
    val displayName : String ="",
    val hp : String="",
    val maxHp: String="",
    val exp : String="",
    val maxExp : String="",
    val mana : String="",
    val maxMana : String="",
    val habCoin : String="",
    val greenCrystal : String="",
    val rpgClass : String="",
    val level : String="",
    val isLoading : Boolean =false,
    val isBlank : Boolean =false
)
