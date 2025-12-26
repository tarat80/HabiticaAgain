package com.example.habiticaagain.data.localdatabase.modelsLocal.content

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "mount")
data class Mount(
    @PrimaryKey
    val key: String,
    val type: String,
    val potion: String?,
    val egg: String?,
    val text: String,
    )
