package com.example.habiticaagain.presentation.authorizedArea.tasksScreen.appHeader

data class HeaderState(
    val displayName : String ="",
    val hp : Double =0.0,
    val maxHp: Int=0,
    val exp : Double=0.0,
    val maxExp :Int=0,
    val mana : Double=0.0,
    val maxMana : Int=0,
    val rpgClass : String="",
    val level : String="",
    val isLoading : Boolean =false,
    val isBlank : Boolean =false,
    val greenCrystals : String ="",
    val habiticGold : String=""
)
