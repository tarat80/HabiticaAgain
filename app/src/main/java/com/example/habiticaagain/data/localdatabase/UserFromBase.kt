package com.example.habiticaagain.data.localdatabase

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.habiticaagain.data.dataremote.modelsRemote.user.Achievement
import com.example.habiticaagain.data.dataremote.modelsRemote.user.User
import com.google.gson.JsonElement

@Entity(tableName = "users")
data class UserFromBase(
    @PrimaryKey
    val id: String,
    val displayName: String,
    val hp: Double,
    val maxHp: Int,
    val exp: Double,
    val maxExp: Int,
    val mana: Double,
    val maxMana: Int,
    val rpgClass: String,
    val level: String,
    val greenCrystals: Int,
    val habiticGold: Int
)

