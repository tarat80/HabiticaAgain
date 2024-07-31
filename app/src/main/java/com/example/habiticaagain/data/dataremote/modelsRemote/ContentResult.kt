package com.example.habiticaagain.data.dataremote.modelsRemote

import com.google.gson.annotations.SerializedName

data class ContentResult(
@SerializedName("spells")
val spells : Map<String , Map<String, Spell>>
)

data class Spell(
    val text : String,
    val mana :Int,
    val lvl:Int,
    val target :String,
    val notes:String,
    val bulk : Boolean,
    val key: String
)



