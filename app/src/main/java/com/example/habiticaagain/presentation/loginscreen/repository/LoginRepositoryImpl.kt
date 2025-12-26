package com.example.habiticaagain.presentation.loginscreen.repository

import com.example.habiticaagain.data.dataremote.apiclient.LoginApiClient
import com.example.habiticaagain.data.dataremote.auth.UserAuth
import com.example.habiticaagain.presentation.loginscreen.UserAuthResponseUi
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LoginRepositoryImpl @Inject constructor(
    private val apiClient: LoginApiClient,
   // private val datastoreWrapper: DatastoreWrapper,
 //   private val encryptDecrypt: EncryptDecrypt
) : LoginRepository {

    override suspend fun onLogin(userAuth: UserAuth): UserAuthResponseUi {
        apiClient.connectUser(userAuth.username,userAuth.password,userAuth.confirmPassword,userAuth.email)
            ?.let { return (it.convertTo()) }
        return UserAuthResponseUi()
    }
}