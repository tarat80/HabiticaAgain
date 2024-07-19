package com.example.habiticaagain.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class NavViewModel @Inject constructor() : ViewModel() {

    var state by mutableStateOf(NavState())
        private set

    fun onNavigate() {
        state= if (state.isAuthorised) {
            state.copy(navigObject = NavigationObjects.Main)
        } else {
            state.copy(navigObject = NavigationObjects.IntroFirst)
        }
    }
}

data class NavState(
    val navigObject: NavigationObjects
        = NavigationObjects.IntroFirst,
    val isAuthorised: Boolean = false
)