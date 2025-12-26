package com.example.habiticaagain.data.localdatabase.modelsLocal.content

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(
    tableName = "background"
)
data class BackGround(
    @PrimaryKey
    val key: String,
    val set: String,
    val price: Int,
    val text: String,
    val notes: String
)

