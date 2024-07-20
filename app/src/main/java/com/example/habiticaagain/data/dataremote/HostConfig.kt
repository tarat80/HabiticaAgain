package com.example.habiticaagain.data.dataremote

import android.content.Context
import com.example.habiticaagain.data.localStore.DataStoreWrapper
import kotlinx.coroutines.flow.first
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class HostConfig @Inject constructor(
    private val dataStoreWrapper: DataStoreWrapper,
    private val keyHelper: KeyHelper?,
    context: Context
) {
   /*
    private suspend fun loadAPIKey(): String {
        val temp = dataStoreWrapper.authFlow().first()
        var apiKey = ""
        if (temp.userId.isNotBlank()) apiKey = keyHelper?.decrypt(temp.userId) ?:""
        if (temp.apiKey.isNotBlank()) {
            keyHelper?.encrypt(temp.apiKey)?.let { dataStoreWrapper.putUserId(it) }
            apiKey = temp.apiKey
            dataStoreWrapper.putApiKey("")
        }
        return apiKey
    }*/
}
