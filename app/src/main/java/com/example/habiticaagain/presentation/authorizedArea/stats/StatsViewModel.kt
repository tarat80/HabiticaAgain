package com.example.habiticaagain.presentation.authorizedArea.stats

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class StatsViewModel @Inject constructor(
  private val statsRepository: StatsRepository
) : ViewModel(){

init {
    viewModelScope.launch {
        state=statsRepository.getStats().toString()
    }
}
 var state by mutableStateOf("")
     private set
}