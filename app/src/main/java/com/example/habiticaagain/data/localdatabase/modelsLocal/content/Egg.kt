package com.example.habiticaagain.data.localdatabase.modelsLocal.content

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "egg")
data class Egg(
    val mountText : String,
    val adjective : String,
    val value :Int,
    @PrimaryKey
    val key: String,
    val notes : String,

)
