package com.example.habiticaagain.data.dataremote.modelsRemote.content.contentquest

import com.example.habiticaagain.data.localdatabase.modelsLocal.content.Quest
import com.example.habiticaagain.domain.mapper.ConvertibleTo

data class ContentQuest(
    val text: String,
    val notes: String,
    val goldValue: Int,
    val category: String,
    val unlockCondition: UnlockCondition?,
    val boss: Boss?,
    val drop: Drop,
    val key: String
) : ConvertibleTo<Quest> {
    override fun convertTo(): Quest {
        return Quest(
            text = text,
            notes = notes,
            goldValue = goldValue,
            category=category,
            unlockConditionAlias = unlockCondition?.condition ?:"",
            unlockConditionText = unlockCondition?.text ?:"",
            bossName = boss?.name ?:"",
            bossHp = boss?.hp ?:0,
            bossDef = boss?.def ?:0.0,
            bossStr = boss?.str ?:0.0 ,
            dropGp = drop.gp,
            dropExp = drop.exp,
            key = key
        )
    }
}





