package com.example.habiticaagain.data.localdatabase.modelsLocal.content

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "pet")
data class Pet(
    @PrimaryKey
    val key: String,
    val type: String,
    val potion: String?,
    val egg: String?,
    val text: String,
)
