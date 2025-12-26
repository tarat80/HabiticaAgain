package com.example.habiticaagain.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.habiticaagain.data.cashingRepository.CashingRepository
import com.example.habiticaagain.data.dataremote.apiclient.NotificationsManager
import com.example.habiticaagain.data.localStore.DataStoreWrapper
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val dataStoreWrapper: DataStoreWrapper,
    private val manager: NotificationsManager,
    private val cashing: CashingRepository
) : ViewModel() {

    init {
        viewModelScope.launch {
            dataStoreWrapper.authFlow().collect { isAuthorized->
                state = state.copy(
                    isAuth = isAuthorized,
                    isLoading = true
                )
                if (isAuthorized == true) {
                    cashing.cashContent("ru")
                    cashing.cashUser()
                }
                state = state.copy(isLoading = false)
            }
        }
    }

    var state by mutableStateOf(State())
        private set


}

data class State(
    val navObject: Nav
    = Nav.IntroFirst,
    val isAuth: Boolean? = null,
    val notifications: String = "",
    val isLoading: Boolean = true
)