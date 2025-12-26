package com.example.habiticaagain.presentation.authorizedArea.petsmounts

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PetsMountsViewModel @Inject constructor(
    private val rep: PetsMountsRepository
) : ViewModel() {

    init {
        viewModelScope.launch {
            delay(1)
            state = state.copy(
                pets = rep.getPets(),

            )

        }
    }

    var state by mutableStateOf(PMState())
        private set

}