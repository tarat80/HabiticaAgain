package com.example.habiticaagain.data.localdatabase

import androidx.room.Database
import androidx.room.RoomDatabase


@Database(entities =
[
    UserFromBase::class,
    Egg::class,
    Food::class,
    HatchingPotion::class,
    Mount::class,
    Pet::class,
    InventoryQuest::class
                     ],
    version = 4, exportSchema = false)

abstract class UserDataBase : RoomDatabase() {
    abstract fun userDao(): UserDao

    abstract fun inventoryDao() : InventoryDao
}