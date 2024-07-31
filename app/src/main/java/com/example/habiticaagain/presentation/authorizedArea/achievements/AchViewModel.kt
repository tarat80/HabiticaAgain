package com.example.habiticaagain.presentation.authorizedArea.achievements

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.habiticaagain.data.dataremote.apiclient.ApiClient
import com.example.habiticaagain.data.dataremote.modelsRemote.user.retrieveAch
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AchViewModel @Inject constructor(
    private val apiClient: ApiClient

) : ViewModel() {
    init {
        viewModelScope.launch {

            apiClient.retrieveUser()?.let {
                   state = it.retrieveAch().toString()
               }
            }
        }


    var state by mutableStateOf("")
        private set
}