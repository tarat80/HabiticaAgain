package com.example.habiticaagain.presentation.authorizedArea.inventoryitems

import com.example.habiticaagain.data.localdatabase.Egg
import com.example.habiticaagain.data.localdatabase.Food
import com.example.habiticaagain.data.localdatabase.HatchingPotion
import com.example.habiticaagain.data.localdatabase.InventoryQuest

data class ItemState(
    val userId: String ="",
    val eggs : List<Egg> = listOf(),
    val food : List<Food> = listOf(),
    val hpotion : List<HatchingPotion> = listOf(),
    val quest : List<InventoryQuest> = listOf()
)
