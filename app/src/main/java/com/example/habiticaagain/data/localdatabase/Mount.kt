package com.example.habiticaagain.data.localdatabase

import androidx.room.Entity

@Entity(tableName = "mount",
    primaryKeys = ["userId","name"])
data class Mount(
    val userId : String,
    val name : String,
    val isOwned: Boolean
)