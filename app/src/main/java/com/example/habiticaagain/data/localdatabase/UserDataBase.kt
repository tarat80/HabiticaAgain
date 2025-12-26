package com.example.habiticaagain.data.localdatabase

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.habiticaagain.data.localdatabase.modelsLocal.content.BackGround
import com.example.habiticaagain.data.localdatabase.modelsLocal.content.CustomizeAvatar
import com.example.habiticaagain.data.localdatabase.modelsLocal.content.Egg
import com.example.habiticaagain.data.localdatabase.modelsLocal.content.Food
import com.example.habiticaagain.data.localdatabase.modelsLocal.content.GearPart
import com.example.habiticaagain.data.localdatabase.modelsLocal.content.HatchingPotion
import com.example.habiticaagain.data.localdatabase.modelsLocal.content.Mount
import com.example.habiticaagain.data.localdatabase.modelsLocal.content.Pet
import com.example.habiticaagain.data.localdatabase.modelsLocal.content.Quest
import com.example.habiticaagain.data.localdatabase.modelsLocal.content.SingleObjAndQuestions
import com.example.habiticaagain.data.localdatabase.modelsLocal.content.Special
import com.example.habiticaagain.data.localdatabase.modelsLocal.content.Spell
import com.example.habiticaagain.data.localdatabase.modelsLocal.user.EquipOrCostumePart
import com.example.habiticaagain.data.localdatabase.modelsLocal.user.Owned
import com.example.habiticaagain.data.localdatabase.modelsLocal.user.UserFromBase


@Database(
    entities =
    [
        UserFromBase::class,
        Owned::class,
        EquipOrCostumePart::class,

        BackGround::class,
        CustomizeAvatar::class,
        Egg::class,
        Food::class,
        GearPart::class,
        HatchingPotion::class,
        Mount::class,
        Pet::class,
        Quest::class,
        Special::class,
        Spell::class,
        SingleObjAndQuestions::class
    ],
    version = 1, exportSchema = false
)

abstract class UserDataBase : RoomDatabase() {
    abstract fun userDao(): ReadingUserDao

    abstract fun inventoryDao(): CashingUserDao

    abstract fun cashingContentDao(): CashingContentDao

    abstract fun readingContentDao(): ReadingContentDao
}