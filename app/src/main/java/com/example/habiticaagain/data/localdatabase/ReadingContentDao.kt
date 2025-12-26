package com.example.habiticaagain.data.localdatabase

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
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
interface ReadingContentDao {

    @Query("SELECT * FROM egg")
    suspend fun getEggs(): List<Egg>

    @Query("SELECT * FROM food")
    suspend fun getFood(): List<Food>

    @Query("SELECT * FROM gear_part")
    suspend fun getGear(): List<GearPart>

    @Query("SELECT * FROM hatching_potion")
    suspend fun getHatch(): List<HatchingPotion>

    @Query("SELECT * FROM pet")
    suspend fun getPets(): List<Pet>

    @Query("SELECT * FROM mount")
    suspend fun getMount(): List<Mount>

    @Query("SELECT * FROM quest")
    suspend fun getQuest(): List<Quest>

    @Query("SELECT * FROM special")
    suspend fun getSpecial(): List<Special>

    @Query("SELECT * FROM spell")
    suspend fun getSpells(): List<Spell>

    @Query("SELECT * FROM avatar_customizations")
    suspend fun getCustomizations(): List<CustomizeAvatar>

    @Query("SELECT * FROM background")
    suspend fun getBackGrounds(): List<BackGround>

    @Query("SELECT * FROM armoire_potion_questions")
    suspend fun getArmPotQuestions(): List<SingleObjAndQuestions>
}