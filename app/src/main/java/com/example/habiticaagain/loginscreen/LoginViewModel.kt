package com.example.habiticaagain.loginscreen

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(

) : ViewModel(), Ui {

    var state by mutableStateOf(LoginState())
        private set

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

    }

    fun onAnyclk(uiCargo : UiCargo){
        uiCargo.unpack(this)
    }
}


data class LoginState(
    val name: String = "",
    val password: String = "",
    val repeatedPassword: String = "",
    val email: String = ""
)