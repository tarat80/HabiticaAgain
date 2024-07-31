package com.example.habiticaagain.data.localdatabase

import androidx.room.Entity

@Entity(tableName = "food",
    primaryKeys = ["userId","name"]
)
data class Food(
    val userId : String,
    val name : String,
    val quantity : Int
)