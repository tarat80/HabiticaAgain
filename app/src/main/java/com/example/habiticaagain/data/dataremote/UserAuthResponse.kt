package com.example.habiticaagain.data.dataremote

import com.example.habiticaagain.mapper.ConvertibleTo
import com.example.habiticaagain.presentation.UserAuthResponseUi

class UserAuthResponse (
    var apiToken: String,
    val newUser: Boolean,
    val id: String
): ConvertibleTo<UserAuthResponseUi> {
    // we need apiToken and token, as both are possible returns
    var token: String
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


