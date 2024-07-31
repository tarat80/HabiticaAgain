package com.example.habiticaagain.data.localdatabase

import androidx.room.Entity

@Entity(tableName = "quest",
    primaryKeys = ["userId","name"])
data class InventoryQuest(
    val userId: String,
    val name: String,
    val quantity: Int
)