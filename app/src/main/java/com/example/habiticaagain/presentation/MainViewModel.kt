package com.example.habiticaagain.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.habiticaagain.data.dataremote.apiclient.ApiClient
import com.example.habiticaagain.data.dataremote.apiclient.NotificationsManager
import com.example.habiticaagain.data.localStore.DataStoreWrapper
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val dataStoreWrapper: DataStoreWrapper,
    private val apiClient: ApiClient,
    private val notificationsManager: NotificationsManager
) : ViewModel() {

    init {
        viewModelScope.launch {
            dataStoreWrapper.authFlow().collect {
                state = state.copy(
                    isAuth = it,
                    isLoading = true)
                apiClient.buildApi(state.isAuth ?:false)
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
    val notifs: String = "",
    val isLoading : Boolean =true
)