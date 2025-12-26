package com.example.habiticaagain.data.dataremote.modelsRemote.content

import com.example.habiticaagain.data.localdatabase.modelsLocal.content.Special
import com.example.habiticaagain.domain.mapper.ConvertibleTo

data class ContentSpecial(
    val text: String,
    val mana : Int,
    val value : Int,
    val previousPurchase : Boolean,
    val target : String,
    val notes : String,
    val limited : Boolean,
    val key: String
) : ConvertibleTo<Special> {
    override fun convertTo(): Special {
       return Special(
           text, mana, value, previousPurchase,
           target, notes, limited, key
       )
    }
}
