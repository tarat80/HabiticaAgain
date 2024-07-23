package com.example.habiticaagain.presentation.authorizedArea

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.habiticaagain.data.EncryptedFileWrapper
import com.example.habiticaagain.data.dataremote.ApiService
import com.example.habiticaagain.data.dataremote.apiclient.ApiClient
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthorizedViewModel @Inject constructor(
    private val encrypt: EncryptedFileWrapper,
    private val apiClient: ApiClient,
    ) : ViewModel() {

    var state by mutableStateOf("")
        private set

    init {
        viewModelScope.launch {
            val temp = encrypt.readEncryptedUnsafe()
            state = temp.toString()
        }
    }

    fun onBtnClk() {
        viewModelScope.launch {
            apiClient.retrieveUser()?.let {
                state = it.id+"                  "+
                        it.balance.toString()+"         "+
                        it.lastCron.toString()+"        "+
                        it.streakCount.toString()+"         "+
                        it.versionNumber.toString()+"      "+
                        it.loginIncentives.toString()+"          "+
                        it.needsCron.toString()+"              "+
                        it.stats.habitClass+"          "+
                        it.stats.toNextLevel.toString()+"          "
            }
        }
    }
}