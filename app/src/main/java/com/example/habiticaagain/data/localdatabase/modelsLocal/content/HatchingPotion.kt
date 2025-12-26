package com.example.habiticaagain.data.localdatabase.modelsLocal.content

import androidx.room.Entity
import androidx.room.PrimaryKey
@Entity(tableName = "hatching_potion")
data class HatchingPotion(
    val value :Int,
    @PrimaryKey
    val key: String,
    val text: String,
    val notes : String,
    val premium: Boolean,
    val limited : Boolean
)
