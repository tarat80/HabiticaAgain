package com.example.habiticaagain.presentation.authorizedArea.equipment

import com.example.habiticaagain.data.localdatabase.ReadingContentDao
import com.example.habiticaagain.data.localdatabase.ReadingUserDao
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class EqRepositoryImpl @Inject constructor(
    private val userDao: ReadingUserDao,
    private val contentDao: ReadingContentDao
) : EquipmentRepository {
    override suspend fun getEqAndCostume(id: String) : String{
     /*   val gear = contentDao.getGear()
        val equipment= userDao.getEquipOrCostume(id = id, isCostume = false)
            .mapNotNull { equipped -> gear.find { equipped.itemName == it.key } }
        val costume = userDao.getEquipOrCostume(id=id, isCostume = true)
            .mapNotNull { cost-> gear.find {cost.itemName==it.key } }
        return equipment.toString()+costume.toString()*/
        return userDao.getEquipOrCostumeDet(id = id, isCostume = false).toString()
    }

}