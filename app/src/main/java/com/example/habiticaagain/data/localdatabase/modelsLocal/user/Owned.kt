package com.example.habiticaagain.data.localdatabase.modelsLocal.user

import androidx.room.Entity

@Entity(
    tableName = "owned_by_user",
    primaryKeys = ["userId","name","type"]
    )
data class Owned(
    val userId: String,
    val name: String,
    val type : String,
    val quantity: Int=0,  //food egg potion quest
    val trained : Int=0,  //pet
)
