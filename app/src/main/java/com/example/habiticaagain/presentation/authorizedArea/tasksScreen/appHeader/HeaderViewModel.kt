package com.example.habiticaagain.presentation.authorizedArea.tasksScreen.appHeader

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.habiticaagain.data.localStore.DataStoreWrapper
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HeaderViewModel @Inject constructor(
    private val headerRepository: HeaderRepository,
    private val mapper: Cargo.Mapper<HeaderState>,
    private val dataStoreWrapper: DataStoreWrapper
) : ViewModel() {

    init {
        viewModelScope.launch {
            headerRepository.loadUserRemoteToDb().collect {
                delay(1)
                state = it.combine(mapper, state)
            }
            val id = dataStoreWrapper.idFlow().first()
            headerRepository.loadUserFromDb(id).collect {
                 state = it.combine(mapper, state)
            }
        }
    }

    var state by mutableStateOf(HeaderState())
        private set
}