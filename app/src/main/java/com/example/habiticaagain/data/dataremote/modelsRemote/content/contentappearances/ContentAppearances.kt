package com.example.habiticaagain.data.dataremote.modelsRemote.content.contentappearances

import com.example.habiticaagain.data.localdatabase.modelsLocal.content.CustomizeAvatar
import com.example.habiticaagain.domain.mapper.ConvertibleTo

data class ContentAppearances(
    val hair: Map<String, Map<String, CustItem>>,
    val shirt: Map<String, CustItem>,
    val size: Map<String, CustItem>,
    val skin: Map<String, CustItem>,
    val chair: Map<String, CustItem>
) : ConvertibleTo<List<CustomizeAvatar>> {
    override fun convertTo(): List<CustomizeAvatar> {
        val temp = mutableListOf<CustomizeAvatar>()
        hair.forEach { subtype ->
            subtype
                .value.forEach {
                    temp += CustomizeAvatar(
                        type = "hair",
                        subtype = subtype.key,
                        key = it.key,
                        price = it.value.price,
                        text = it.value.text,
               //         set = it.value.set
                    )
                }
        }
        temp += shirt.map {
            CustomizeAvatar(
                type = "shirt",
                key = it.key,
                price = it.value.price,
                text = it.value.text,
           //     set = it.value.set
            )
        } +
                size.map {
                    CustomizeAvatar(
                        type = "size",
                        key = it.key,
                        price = it.value.price,
                        text = it.value.text,
                 //       set = it.value.set
                    )
                } +
                skin.map {
                    CustomizeAvatar(
                        type = "skin",
                        key = it.key,
                        price = it.value.price,
                        text = it.value.text,
                  //      set = it.value.set
                    )
                } +
                chair.map {
                    CustomizeAvatar(
                        type = "chair",
                        key = it.key,
                        price = it.value.price,
                        text = it.value.text,
                  //      set = it.value.set
                    )
                }
        return temp
    }
}









