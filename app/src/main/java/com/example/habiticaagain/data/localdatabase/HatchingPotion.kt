package com.example.habiticaagain.data.localdatabase

import androidx.room.Entity

@Entity(tableName = "hatching_potion",
    primaryKeys = ["userId","name"])
data class HatchingPotion(
    val userId: String,
    val name: String,
    val quantity: Int
)