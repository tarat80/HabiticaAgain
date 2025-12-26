package com.example.habiticaagain.data.localdatabase.modelsLocal.user

import androidx.room.Entity
import androidx.room.PrimaryKey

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
    val level: Int,
    val greenCrystals: Int,
    val habitGold: Int,
    val constitution: Int,
    val strength: Int,
    val per: Int,
    val intelligence: Int,
    val points: Int
)

