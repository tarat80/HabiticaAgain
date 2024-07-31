package com.example.habiticaagain.presentation.authorizedArea

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class DraverMenuViewModel @Inject constructor() : ViewModel() {

    var state by mutableStateOf(menuItems()[0])
        private set

    fun onClick(itemOfMenu: ItemOfMenu) {
        state = itemOfMenu
    }
}