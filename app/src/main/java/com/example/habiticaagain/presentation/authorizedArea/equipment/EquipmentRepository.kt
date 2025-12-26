package com.example.habiticaagain.presentation.authorizedArea.equipment

interface EquipmentRepository {

    suspend fun getEqAndCostume( id : String) : String
}