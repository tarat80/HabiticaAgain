package com.example.habiticaagain.presentation.loginscreen.repository

import com.example.habiticaagain.data.dataremote.auth.UserAuth
import com.example.habiticaagain.presentation.loginscreen.UserAuthResponseUi

interface LoginRepository {

    suspend fun onLogin(userAuth: UserAuth) : UserAuthResponseUi

}