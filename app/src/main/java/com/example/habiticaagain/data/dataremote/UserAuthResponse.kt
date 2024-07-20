package com.example.habiticaagain.data.dataremote

import com.example.habiticaagain.domain.mapper.ConvertibleTo
import com.example.habiticaagain.presentation.loginscreen.UserAuthResponseUi

class UserAuthResponse (
    private var apiToken: String,
    val newUser: Boolean,
    private val id: String
): ConvertibleTo<UserAuthResponseUi> {

    private var token: String
        get() { return apiToken }
        set(value) { apiToken = value }

    override fun convertTo(): UserAuthResponseUi {
        val temp = apiToken.ifBlank { token }
        return UserAuthResponseUi(
            apiToken = temp,
            id = id
        )
    }
}


