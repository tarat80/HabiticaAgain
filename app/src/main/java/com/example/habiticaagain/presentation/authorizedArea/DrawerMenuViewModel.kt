package com.example.habiticaagain.presentation.authorizedArea

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.habiticaagain.presentation.Nav
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class DrawerMenuViewModel @Inject constructor() : ViewModel() {

    var state by mutableStateOf<Nav>(Nav.Tasks)
        private set

    fun onClick(itemOfMenu: Nav) {
        state = itemOfMenu
    }
}