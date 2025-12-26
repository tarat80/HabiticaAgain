package com.example.habiticaagain.data.localdatabase.modelsLocal.content

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "spell")
data class Spell(
    val text: String,
    val mana: Int,
    val lvl: Int,
    val target: String,
    val notes: String,
    val bulk: Boolean,
    @PrimaryKey
    val key: String,
    val rpgClass : String
)
