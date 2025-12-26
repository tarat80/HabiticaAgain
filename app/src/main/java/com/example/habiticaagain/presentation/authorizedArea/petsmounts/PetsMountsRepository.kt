package com.example.habiticaagain.presentation.authorizedArea.petsmounts

import com.example.habiticaagain.data.localdatabase.modelsLocal.content.Mount
import com.example.habiticaagain.data.localdatabase.modelsLocal.content.Pet

interface PetsMountsRepository {

    suspend fun getPets() : List<PetUi>

    suspend fun getMounts() : List<Mount>
}