package com.example.habiticaagain.data.dataremote.modelsRemote.content

import com.example.habiticaagain.data.localdatabase.modelsLocal.content.Food
import com.example.habiticaagain.domain.mapper.ConvertibleTo

data class ContentFood(
    val text : String,
    val textA : String,
    val textThe : String,
    val target : String,
    val value : Int,
    val key : String,
    val notes : String,
    val canDrop : Boolean
) : ConvertibleTo<Food> {
    override fun convertTo(): Food {
       return Food(text, textA, textThe, target,
           value, key, notes, canDrop)
    }
}
