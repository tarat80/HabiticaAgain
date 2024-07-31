package com.example.habiticaagain.presentation.loginscreen

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.habiticaagain.data.localStore.EncryptedFileWrapper
import com.example.habiticaagain.data.dataremote.auth.UserAuth
import com.example.habiticaagain.data.localStore.DataStoreWrapper
import com.example.habiticaagain.presentation.loginscreen.repository.LoginRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginRepository: LoginRepository,
    private val dataStoreWrapper: DataStoreWrapper,
    private val encryptedFileWrapper: EncryptedFileWrapper
) : ViewModel(), Ui {

    var state by mutableStateOf(LoginState())
        private set

    private var job: Job? = null

    override fun onName(string: String) {
        state = state.copy(name = string)
    }

    override fun onPassword(string: String) {
        state = state.copy(password = string)
    }

    override fun onRepeatPass(string: String) {
        state = state.copy(repeatedPassword = string)
    }

    override fun onEmail(string: String) {
        state = state.copy(email = string)
    }

    override fun onButtonClk() {

        job?.cancel()
        job = viewModelScope.launch {
            loginRepository.onLogin(UserAuth()).let { result ->
                if (
                    result.apiToken.isNotBlank() &&
                    result.id.isNotBlank()
                ) {
                    dataStoreWrapper.setAuthorizationState(true, result.id)
                    encryptedFileWrapper.writeEncryptedUnsafe(
                        result.apiToken + result.id
                    )
                }
            }
        }
    }

    override fun onScreenLoaded() {
        viewModelScope.launch {
            dataStoreWrapper.setAuthorizationState(false,"")
            encryptedFileWrapper.clear()
        }
    }

    fun onAnyClk(uiCargo: UiCargo) {
        uiCargo.unpack(this)
    }
}


data class LoginState(
    val name: String = "",
    val password: String = "",
    val repeatedPassword: String = "",
    val email: String = "",
    val id: String = "",
)