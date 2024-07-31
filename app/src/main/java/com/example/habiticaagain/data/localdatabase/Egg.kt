package com.example.habiticaagain.data.localdatabase

import androidx.room.Entity


@Entity(tableName = "eggs",
    primaryKeys = ["userId","name"]
    )
data class Egg(
    val userId: String,
    val name: String,
    val quantity: Int,
)

