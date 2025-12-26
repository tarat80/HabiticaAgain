package com.example.habiticaagain.data.dataremote.modelsRemote.content

import com.example.habiticaagain.data.localdatabase.modelsLocal.content.Pet
import com.example.habiticaagain.domain.mapper.ConvertibleTo

data class ContentPet(
    val key: String,
    val type: String,
    val potion: String,
    val egg: String,
    val text: String
) : ConvertibleTo<Pet> {
    override fun convertTo(): Pet {
        return Pet(
            key, type, potion, egg, text
        )
    }
}
