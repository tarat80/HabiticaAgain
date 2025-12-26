package com.example.habiticaagain.presentation.authorizedArea.petsmounts

import com.example.habiticaagain.data.localStore.DataStoreWrapper
import com.example.habiticaagain.data.localdatabase.ReadingContentDao
import com.example.habiticaagain.data.localdatabase.ReadingUserDao
import com.example.habiticaagain.data.localdatabase.modelsLocal.content.Mount
import com.example.habiticaagain.data.localdatabase.modelsLocal.content.Pet
import kotlinx.coroutines.flow.first
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PetsMountsRepositoryImpl @Inject constructor(
    private val content: ReadingContentDao,
    private val user: ReadingUserDao,
    private val dataStoreWrapper: DataStoreWrapper
) : PetsMountsRepository {

    override suspend fun getPets(): List<PetUi> {
        val id = dataStoreWrapper.idFlow().first()
        val temp = listOf("pet", "egg", "hatching_potion")
            .map { user.getOwned(id, it).map { owned -> owned.name } }
        return content.getPets().map { it.convert(temp) }
    }

    override suspend fun getMounts(): List<Mount> {
        return content.getMount()
    }

}

private fun Pet.convert(list: List<List<String>>): PetUi {
    if (list[0].contains(this.key)) return PetUi.IsOwned(
        type = this.type,
        text = this.text
    )
    if (this.egg.isNullOrBlank() || this.potion.isNullOrBlank()) return PetUi.NoHatch(
        type = this.type,
        text = this.text
    )
    if (list[1].contains(this.egg) && list[2].contains(this.potion)) return PetUi.IsAbleTO(
        type = this.type,
        potion = this.potion,
        egg = this.egg,
        text = this.text
    )
    if (list[1].contains(this.egg)) return PetUi.HaveEgg(
        type = this.type,
        potion = this.potion,
        egg = this.egg,
        text = this.text
    )
    if (list[2].contains(this.potion)) return PetUi.HaveHPot(
        type = this.type,
        potion = this.potion,
        egg = this.egg,
        text = this.text
    )
    return PetUi.NoEggNoPot(
        type = this.type,
        potion = this.potion,
        egg = this.egg,
        text = this.text
    )
}



