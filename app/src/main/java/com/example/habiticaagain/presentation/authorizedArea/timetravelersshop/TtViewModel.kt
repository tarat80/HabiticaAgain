package com.example.habiticaagain.presentation.authorizedArea.timetravelersshop

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.habiticaagain.data.dataremote.apiclient.AuthorizedApiClient
import com.example.habiticaagain.data.localdatabase.ReadingContentDao
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TtViewModel @Inject constructor(
    private val apiClient: AuthorizedApiClient,
    private val readingContentDao: ReadingContentDao
) : ViewModel(){
    init {
        viewModelScope.launch {
                val  temp= apiClient.retrieveUser()?.items?.mounts.toString()
            state= temp.toString()
        }
    }
    var state by mutableStateOf("")
        private set
}