package com.example.habiticaagain.presentation.authorizedArea.skills

import com.example.habiticaagain.data.dataremote.apiclient.ApiClient
import com.example.habiticaagain.data.dataremote.modelsRemote.Spell
import com.example.habiticaagain.data.localStore.DataStoreWrapper
import com.example.habiticaagain.data.localdatabase.UserDao
import kotlinx.coroutines.flow.first
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SkillRepositoryImpl @Inject constructor(
    private val dataStoreWrapper: DataStoreWrapper,
    private val userDao: UserDao,
    private val apiClient: ApiClient
) : SkillRepository {

    override suspend fun getSkills(): List<Spell> {
        val userId = dataStoreWrapper.idFlow().first()
        val userClass = userDao.getUser(userId).first()?.rpgClass
        val lng = dataStoreWrapper.lngFlow().first()
        var temp = emptyList<Spell>()
        if (listOf("wizard", "warrior").contains(userClass)) {
            temp = apiClient.getContent(language = lng)?.spells?.get(userClass)?.map { it.value } ?: listOf()
        }
        return temp
    }
}