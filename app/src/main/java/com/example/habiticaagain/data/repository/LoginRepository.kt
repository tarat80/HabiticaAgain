package com.example.habiticaagain.data.repository

import com.example.habiticaagain.data.dataremote.auth.UserAuth
import com.example.habiticaagain.presentation.UserAuthResponseUi

interface LoginRepository {

    suspend fun onLogin(userAuth: UserAuth) : UserAuthResponseUi

}