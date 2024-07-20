package com.example.habiticaagain.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.habiticaagain.data.localStore.DataStoreWrapper
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val dataStoreWrapper: DataStoreWrapper,
) : ViewModel() {

init{
    viewModelScope.launch {
        dataStoreWrapper.authFlow().collect {
            state=state.copy(isAuth = it.isAuthorized)
        }
    }
}

    var state by mutableStateOf(NavState())
        private set

    fun onNavigate(){}
}

data class NavState(
    val navigObject: NavigationObjects
        = NavigationObjects.IntroFirst,
    val isAuth : Boolean = false
    )