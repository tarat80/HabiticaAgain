package com.example.habiticaagain.presentation.loginscreen.repository

import com.example.habiticaagain.data.dataremote.ApiService
import com.example.habiticaagain.data.dataremote.apiclient.ApiClient
import com.example.habiticaagain.data.dataremote.auth.UserAuth
import com.example.habiticaagain.presentation.loginscreen.UserAuthResponseUi
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LoginRepositoryImpl @Inject constructor(
    private val apiClient: ApiClient,
   // private val datastoreWrapper: DatastoreWrapper,
 //   private val encryptDecrypt: EncryptDecrypt
) : LoginRepository {

    override suspend fun onLogin(userAuth: UserAuth): UserAuthResponseUi {
        apiClient.connectUser(userAuth.username,userAuth.password)
            ?.let { return (it.convertTo()) }
        return UserAuthResponseUi()
    }
}