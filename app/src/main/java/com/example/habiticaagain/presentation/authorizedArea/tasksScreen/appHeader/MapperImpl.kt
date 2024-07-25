package com.example.habiticaagain.presentation.authorizedArea.tasksScreen.appHeader

import com.example.habiticaagain.domain.models.User
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MapperImpl @Inject constructor() : Cargo.Mapper<HeaderState> {
    override fun onSuccess(data: User, previousState: HeaderState): HeaderState {
        return previousState.copy(
            displayName = data.profile.name,
            hp = data.stats.hp,
            maxHp = data.stats.maxHealth,
            exp = data.stats.exp,
            maxExp = data.stats.toNextLevel,
            mana = data.stats.mp,
            maxMana = data.stats.maxMP,
            rpgClass = data.stats.habitClass,
            level = data.stats.lvl.toString(),
            greenCrystals = (data.balance*4).toInt().toString(),
            habiticGold = data.stats.gp.toInt().toString()
        )
    }

    override fun onLoading(isLoading: Boolean, previousState: HeaderState): HeaderState {
        return previousState.copy(isLoading = isLoading)
    }

    override fun onBlank(previousState: HeaderState): HeaderState {
        return previousState.copy(isBlank = true)
    }
}