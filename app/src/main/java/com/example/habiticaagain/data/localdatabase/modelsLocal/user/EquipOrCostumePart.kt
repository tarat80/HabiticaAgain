package com.example.habiticaagain.data.localdatabase.modelsLocal.user

import androidx.room.Entity

@Entity(
    tableName = "equip",
    primaryKeys = ["userId", "itemSlot", "isCostume"]
)
data class EquipOrCostumePart(
    val userId: String,
    val itemName: String,
    val itemSlot: String,
    val isCostume: Boolean
)
