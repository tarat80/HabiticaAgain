package com.example.habiticaagain.data.dataremote.modelsRemote.content

import com.example.habiticaagain.data.localdatabase.modelsLocal.content.Spell

data class ContentSpell(
    val text: String,
    val mana: Int,
    val lvl: Int,
    val target: String,
    val notes: String,
    val bulk: Boolean,
    val key: String
)


fun ContentSpell.convert(klass : String)
= Spell(
    text = this.text,
    mana = this.mana,
    lvl = this.lvl,
    target = this.target,
    notes=this.notes,
    bulk= this.bulk,
    key = this.key,
    rpgClass = klass
)