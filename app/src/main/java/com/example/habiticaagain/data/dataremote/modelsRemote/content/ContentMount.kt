package com.example.habiticaagain.data.dataremote.modelsRemote.content

import com.example.habiticaagain.data.localdatabase.modelsLocal.content.Mount
import com.example.habiticaagain.data.localdatabase.modelsLocal.content.Pet
import com.example.habiticaagain.domain.mapper.ConvertibleTo

data class ContentMount(
    val key: String,
    val type: String,
    val potion: String,
    val egg: String,
    val text: String
) : ConvertibleTo<Mount> {
    override fun convertTo(): Mount {
        return Mount(
            key, type, potion, egg, text
        )
    }
}
