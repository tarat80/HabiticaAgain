package com.example.habiticaagain.data.localdatabase

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(userFromBase: UserFromBase)

    @Query("SELECT * FROM users WHERE id = :id")
    fun getUser(id : String): Flow<UserFromBase?>


    /*  @Query("SELECT * FROM quotes WHERE quote LIKE '%' || :string  || '%'")
    suspend fun findByName(string: String): List<QuoteEntity>

    @Query("SELECT * FROM quotes WHERE isFavourite LIKE 1")
    suspend fun getFaves(): List<QuoteEntity>

    @Query("SELECT * FROM quotes ORDER BY 2 DESC")
    suspend fun getAll(): List<QuoteEntity>



    @Query("UPDATE quotes SET isFavourite= :newFavFlag WHERE quote= :quote")
    suspend fun update(quote: String, newFavFlag: Boolean)

    @Query("UPDATE quotes SET isFavourite= 0 WHERE quote= :quote")
    suspend fun unFav(quote: String)*/
}
