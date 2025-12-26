package com.example.habiticaagain.data.localdatabase

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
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

@Dao
interface CashingContentDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEggs(list: List<Egg>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFoods(list: List<Food>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertGearParts(list: List<GearPart>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHatchingPots(list: List<HatchingPotion>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPets(list: List<Pet>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMounts(list: List<Mount>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuests(list: List<Quest>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSpecials(list: List<Special>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSpells(list: List<Spell>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCustomizations(list: List<CustomizeAvatar>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBackGrounds(list: List<BackGround>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSingleAndQuestions(list: List<SingleObjAndQuestions>)
}