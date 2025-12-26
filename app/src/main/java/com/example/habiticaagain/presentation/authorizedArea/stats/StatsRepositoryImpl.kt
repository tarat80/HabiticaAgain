package com.example.habiticaagain.presentation.authorizedArea.stats

import com.example.habiticaagain.data.dataremote.apiclient.AuthorizedApiClient
import com.example.habiticaagain.data.localStore.DataStoreWrapper
import com.example.habiticaagain.data.localdatabase.ReadingUserDao
import kotlinx.coroutines.flow.first
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.math.min

@Singleton
class StatsRepositoryImpl @Inject constructor(
    private val reading: ReadingUserDao,
    private val dataStoreWrapper: DataStoreWrapper,
    private val apiClient: AuthorizedApiClient
) : StatsRepository {

    override suspend fun getStats(): Statz {
        val id = dataStoreWrapper.idFlow().first()
        val user = reading.getUser(id = id).first()
        var eqStr = 0
        var eqPer = 0
        var eqInt = 0
        var eqCon = 0
        val temp = reading.getEquipOrCostume(
            id = id, isCostume = false).map { it.itemName }
        apiClient.getContent("ru")
            ?.gear?.flat?.map { it.value }?.filter { temp.contains(it.key) }?.forEach {
                eqStr += it.str
                eqPer += it.per
                eqInt += it.intelligence
                eqCon += it.con
            }
        user?.let {
            return Statz(
                constitution = it.constitution,
                strength = it.strength,
                per = it.per,
                intelligence = it.intelligence,
                points = it.points,
                statsFromLvl = min(50, it.level.div(2)),
                equippedGear = temp.toString()
            )
        } ?: return Statz()
    }

}