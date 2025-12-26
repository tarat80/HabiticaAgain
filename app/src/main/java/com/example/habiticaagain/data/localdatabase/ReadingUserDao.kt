package com.example.habiticaagain.data.localdatabase

import androidx.room.Dao
import androidx.room.Query
import com.example.habiticaagain.data.localdatabase.modelsLocal.EquipCostumeDetailed
import com.example.habiticaagain.data.localdatabase.modelsLocal.user.EquipOrCostumePart
import com.example.habiticaagain.data.localdatabase.modelsLocal.user.Owned
import com.example.habiticaagain.data.localdatabase.modelsLocal.user.UserFromBase
import kotlinx.coroutines.flow.Flow

@Dao
interface ReadingUserDao {



    @Query("SELECT * FROM users WHERE id = :id")
    fun getUser(id : String): Flow<UserFromBase?>

    @Query("SELECT * FROM owned_by_user WHERE userId = :id AND type=:type")
    suspend fun getOwned(id: String, type: String): List<Owned>

    @Query(
        "SELECT * FROM equip WHERE equip.userId = :id " +
                "AND equip.isCostume = :isCostume"
    )
    suspend fun getEquipOrCostume(
        id: String, isCostume: Boolean
    ): List<EquipOrCostumePart>

    @Query(
        "SELECT *,* FROM equip, gear_part WHERE equip.userId = :id " +
                "AND equip.isCostume = :isCostume AND gear_part.`key`=equip.itemName"
    )
    suspend fun getEquipOrCostumeDet(
        id: String, isCostume: Boolean
    ): List<EquipCostumeDetailed>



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
