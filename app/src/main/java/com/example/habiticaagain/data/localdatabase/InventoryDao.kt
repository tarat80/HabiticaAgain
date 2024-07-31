package com.example.habiticaagain.data.localdatabase

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface InventoryDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEggs(list : List<Egg>)

    @Query("SELECT * FROM eggs WHERE userId = :id")
    fun getEggs(id : String): Flow<List<Egg>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFood(list : List<Food>)

    @Query("SELECT * FROM food WHERE userId = :id")
    fun getFood(id : String): Flow<List<Food>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHatchPot(list : List<HatchingPotion>)

    @Query("SELECT * FROM hatching_potion WHERE userId = :id")
    fun getHatchPot(id : String): Flow<List<HatchingPotion>>


    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuests(list : List<InventoryQuest>)

    @Query("SELECT * FROM quest WHERE userId = :id")
    fun getQuests(id : String): Flow<List<InventoryQuest>>
}