package com.example.habiticaagain.presentation.authorizedArea.tasksScreen.appHeader

import com.example.habiticaagain.data.localdatabase.modelsLocal.user.UserFromBase
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MapperImpl @Inject constructor() : Cargo.Mapper<HeaderState> {

    override fun onSuccess(data: UserFromBase, previousState: HeaderState): HeaderState {
        return previousState.copy(
            displayName = data.displayName,
            hp = data.hp,
            maxHp = data.maxHp,
            exp = data.exp,
            maxExp = data.maxExp,
            mana = data.mana,
            maxMana = data.maxMana,
            rpgClass = data.rpgClass,
            level = data.level.toString(),
            greenCrystals = data.greenCrystals.toString(),
            habiticGold = data.habitGold.toString()
        )
    }

    override fun onLoading(isLoading: Boolean, previousState: HeaderState): HeaderState {
        return previousState.copy(isLoading = isLoading)
    }

    override fun onBlank(previousState: HeaderState): HeaderState {
        return previousState.copy(isBlank = true)
    }
}