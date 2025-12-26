package com.example.habiticaagain.presentation.authorizedArea.skills

import com.example.habiticaagain.data.dataremote.apiclient.AuthorizedApiClient
import com.example.habiticaagain.data.dataremote.modelsRemote.content.ContentSpell
import com.example.habiticaagain.data.localStore.DataStoreWrapper
import com.example.habiticaagain.data.localdatabase.ReadingUserDao
import kotlinx.coroutines.flow.first
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SkillRepositoryImpl @Inject constructor(
    private val dataStoreWrapper: DataStoreWrapper,
    private val readingUserDao: ReadingUserDao,
    private val apiClient: AuthorizedApiClient
) : SkillRepository {

    override suspend fun getSkills(): List<ContentSpell> {
        val userId = dataStoreWrapper.idFlow().first()
        val lng = dataStoreWrapper.lngFlow().first()
        var temp = emptyList<ContentSpell>()
        readingUserDao.getUser(userId).first()?.let { user->
            val userClass = user.rpgClass
            if (listOf("wizard", "warrior", "rogue", "healer").contains(userClass)) {
                temp = apiClient.getContent(language = lng)?.spells
                    ?.get(userClass)?.map{spell-> spell.value } ?: listOf()
            }
            temp =temp.filter {  it.lvl <= user.level.toInt() }
        }
        return temp
    }
}