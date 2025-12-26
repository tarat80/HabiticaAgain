package com.example.habiticaagain.data.dataremote.modelsRemote.content

import com.example.habiticaagain.data.localdatabase.modelsLocal.content.Egg
import com.example.habiticaagain.domain.mapper.ConvertibleTo

data class ContentEgg(
    val mountText : String,
    val adjective : String,
    val value :Int,
    val key: String,
    val notes : String,

) : ConvertibleTo<Egg> {
    override fun convertTo(): Egg {
        return Egg(mountText, adjective, value, key, notes)
    }
}
