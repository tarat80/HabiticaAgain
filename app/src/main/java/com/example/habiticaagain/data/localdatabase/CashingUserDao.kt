package com.example.habiticaagain.data.localdatabase

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.habiticaagain.data.localdatabase.modelsLocal.user.EquipOrCostumePart
import com.example.habiticaagain.data.localdatabase.modelsLocal.user.Owned
import com.example.habiticaagain.data.localdatabase.modelsLocal.user.UserFromBase

@Dao
interface CashingUserDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(userFromBase: UserFromBase)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOwned(list: List<Owned>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEquip(list: List<EquipOrCostumePart>)


}