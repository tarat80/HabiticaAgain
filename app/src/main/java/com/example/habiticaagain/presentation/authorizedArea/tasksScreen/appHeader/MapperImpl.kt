package com.example.habiticaagain.presentation.authorizedArea.tasksScreen.appHeader

import com.example.habiticaagain.domain.models.User
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MapperImpl @Inject constructor() : Cargo.Mapper<HeaderState> {
    override fun onSuccess(data: User, previousState: HeaderState): HeaderState {
        return previousState.copy(
            displayName = data.id.toString(),
            hp = data.stats.hp.toString(),
            maxHp = data.stats.maxHealth.toString(),
            exp = data.stats.exp.toString(),
            maxExp = data.stats.toNextLevel.toString(),
            mana = data.stats.mp.toString(),
            maxMana = data.stats.maxMP.toString(),
            habCoin = data.balance.toInt().toString(),
            greenCrystal = "",
            rpgClass = data.stats.habitClass.toString(),
            level = data.stats.lvl.toString()
        )
    }

    override fun onLoading(isLoading: Boolean, previousState: HeaderState): HeaderState {
        return previousState.copy(isLoading = isLoading)
    }

    override fun onBlank(previousState: HeaderState): HeaderState {
        return previousState.copy(isBlank = true)
    }
}