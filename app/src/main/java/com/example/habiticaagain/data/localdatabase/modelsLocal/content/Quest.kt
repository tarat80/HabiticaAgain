package com.example.habiticaagain.data.localdatabase.modelsLocal.content

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "quest")
data class Quest(
    val text: String,
    val notes: String,
    val goldValue: Int,
    val category: String,
    val unlockConditionAlias: String,
    val unlockConditionText: String,
    val bossName: String,
    val bossHp: Int,
    val bossStr: Double,
    val bossDef: Double,
    val dropGp: Int,
    val dropExp: Int,
    @PrimaryKey
    val key: String
)





