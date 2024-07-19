package com.example.habiticaagain.presentation.loginscreen

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.habiticaagain.data.dataremote.auth.UserAuth
import com.example.habiticaagain.data.repository.LoginRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginRepository: LoginRepository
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
            val result = loginRepository.onLogin(UserAuth())
            state = state.copy(
                apitoken = result.apiToken,
                id = result.id
            )
        }
    }

    fun onAnyclk(uiCargo: UiCargo) {
        uiCargo.unpack(this)
    }
}


data class LoginState(
    val name: String = "",
    val password: String = "",
    val repeatedPassword: String = "",
    val email: String = "",
    val apitoken: String = "",
    val token: String = "",
    val id: String = "",
)