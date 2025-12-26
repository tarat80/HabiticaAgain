package com.example.habiticaagain.presentation.authorizedArea.equipment

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.habiticaagain.data.localStore.DataStoreWrapper
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EqViewModel @Inject constructor(
    private val repos: EquipmentRepository,
    private val dataStoreWrapper: DataStoreWrapper
) : ViewModel() {

    var state by mutableStateOf("")
        private set

    init {
        viewModelScope.launch {
            val id = dataStoreWrapper.idFlow().first()
            state = repos.getEqAndCostume(id)
        }

    }
}