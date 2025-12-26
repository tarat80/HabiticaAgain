package com.example.habiticaagain.data.localdatabase.modelsLocal.content

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(
    tableName = "armoire_potion_questions"
)
data class SingleObjAndQuestions(
    val type: String,
    val text: String,
    val notes: String = "",
    val value: Int = 0,
    @PrimaryKey
    val key: String,
)
