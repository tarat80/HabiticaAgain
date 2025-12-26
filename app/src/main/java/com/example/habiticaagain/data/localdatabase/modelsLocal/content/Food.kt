package com.example.habiticaagain.data.localdatabase.modelsLocal.content

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "food")
data class Food(
    val text : String,
    val textA : String?,
    val textThe : String?,
    val target : String?,
    val value : Int,
    @PrimaryKey
    val key : String,
    val notes : String,
    val canDrop : Boolean
)
