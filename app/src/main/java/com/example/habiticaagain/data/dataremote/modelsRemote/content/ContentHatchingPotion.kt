package com.example.habiticaagain.data.dataremote.modelsRemote.content

import com.example.habiticaagain.data.localdatabase.modelsLocal.content.HatchingPotion
import com.example.habiticaagain.domain.mapper.ConvertibleTo

data class ContentHatchingPotion(
    val value :Int,
    val key: String,
    val text: String,
    val notes : String,
    val premium: Boolean,
    val limited : Boolean
) : ConvertibleTo<HatchingPotion> {
    override fun convertTo(): HatchingPotion {
        return  HatchingPotion(
            value, key, text, notes, premium, limited
        )
    }
}
