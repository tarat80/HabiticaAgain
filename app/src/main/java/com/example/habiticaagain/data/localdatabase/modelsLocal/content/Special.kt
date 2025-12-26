package com.example.habiticaagain.data.localdatabase.modelsLocal.content

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "special")
data class Special(
    val text: String,
    val mana : Int,
    val value : Int,
    val previousPurchase : Boolean,
    val target : String,
    val notes : String,
    val limited : Boolean,
    @PrimaryKey
    val key: String
)
