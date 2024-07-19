package com.example.habiticaagain.data.repository

import com.example.habiticaagain.data.dataremote.ApiService
import com.example.habiticaagain.data.dataremote.auth.UserAuth
import com.example.habiticaagain.presentation.loginscreen.UserAuthResponseUi
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LoginRepositoryImpl @Inject constructor(
    private val apiService: ApiService,
   // private val datastoreWrapper: DatastoreWrapper,
 //   private val encryptDecrypt: EncryptDecrypt
) : LoginRepository {

    override suspend fun onLogin(userAuth: UserAuth): UserAuthResponseUi {
        val temp = apiService.auth(userAuth).data
        temp?.let {
            return (it.convertTo())
        }
        return UserAuthResponseUi()
    }
}