package com.example.habiticaagain.data.localdatabase

import androidx.room.Entity

@Entity(tableName = "pets",
    primaryKeys = ["userId","name"]
)
data class Pet(
    val userId : String,
    val name : String,
    val trained : Int,

)