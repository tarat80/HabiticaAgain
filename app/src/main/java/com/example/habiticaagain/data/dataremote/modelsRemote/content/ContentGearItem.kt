package com.example.habiticaagain.data.dataremote.modelsRemote.content

import com.example.habiticaagain.data.localdatabase.modelsLocal.content.GearPart
import com.example.habiticaagain.domain.mapper.ConvertibleTo
import com.google.gson.annotations.SerializedName

data class ContentGearItem(
    val specialClass: String?,
    val twoHanded: Boolean?,
    val season: String?,
    val text: String,
    val notes: String,
    val value: Int,
    val type: String,
    val key: String,
    val set: String,
    val klass: String,
    val index: String,
    val str: Int,
    @SerializedName("int")
    val intelligence: Int,
    val per: Int,
    val con: Int,
) : ConvertibleTo<GearPart> {
    override fun convertTo(): GearPart {
        return GearPart(
            specialClass, twoHanded,
            season, text, notes, value, type, key, set,
            klass, index, str, intelligence, per, con
        )
    }
}
