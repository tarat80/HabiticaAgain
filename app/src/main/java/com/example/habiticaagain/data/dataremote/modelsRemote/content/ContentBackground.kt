package com.example.habiticaagain.data.dataremote.modelsRemote.content

import com.example.habiticaagain.data.localdatabase.modelsLocal.content.BackGround

data class ContentBackground(
    val key: String,
    val set: String,
    val price: Int,
    val text: String,
    val notes: String
)

fun ContentBackground.toLocal(): BackGround {
    return BackGround(
         key, set, price, text, notes
    )
}
