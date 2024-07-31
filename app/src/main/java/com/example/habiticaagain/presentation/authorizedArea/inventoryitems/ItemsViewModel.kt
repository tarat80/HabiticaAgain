package com.example.habiticaagain.presentation.authorizedArea.inventoryitems

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.habiticaagain.data.localStore.DataStoreWrapper
import com.example.habiticaagain.data.localdatabase.InventoryDao
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ItemsViewModel @Inject constructor(
    private val inventoryDao: InventoryDao,
    private val dataStoreWrapper: DataStoreWrapper

) : ViewModel() {

    var state by mutableStateOf(ItemState())
        private set

    init {
        viewModelScope.launch {

            state = state.copy(userId = dataStoreWrapper.idFlow().first())
            val eggs = inventoryDao.getEggs(state.userId).first()
            val food = inventoryDao.getFood(state.userId).first()
            val hpotion = inventoryDao.getHatchPot(state.userId).first()
            val quest = inventoryDao.getQuests(state.userId).first()
            state = state.copy(eggs = eggs, food = food, hpotion = hpotion, quest = quest)
        }
    }


}