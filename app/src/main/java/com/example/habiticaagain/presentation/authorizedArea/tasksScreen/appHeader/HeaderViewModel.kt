package com.example.habiticaagain.presentation.authorizedArea.tasksScreen.appHeader

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HeaderViewModel @Inject constructor(
    private val headerRepository: HeaderRepository,
    private val mapper: Cargo.Mapper<HeaderState>
) : ViewModel() {



    var state by mutableStateOf(HeaderState())
        private set


    fun onClk(){
        viewModelScope.launch {
            headerRepository.getHeaderStats().collect {
                state= it.combine(mapper, state)
            }
        }
    }
}