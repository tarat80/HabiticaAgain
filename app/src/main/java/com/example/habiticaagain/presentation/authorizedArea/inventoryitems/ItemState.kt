package com.example.habiticaagain.presentation.authorizedArea.inventoryitems

import com.example.habiticaagain.data.localdatabase.modelsLocal.user.Owned

data class ItemState(
    val userId: String ="",
    val owned : List<Owned> = listOf(),

    )
