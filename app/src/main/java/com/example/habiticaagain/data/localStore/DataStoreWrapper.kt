package com.example.habiticaagain.data.localStore

import android.app.Application
import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.habiticaagain.data.dataremote.KeyHelper.Companion.ENCRYPTED_KEY
import com.example.habiticaagain.data.dataremote.KeyHelper.Companion.PUBLIC_IV
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

interface DataStoreWrapper {
    suspend fun authFlow(): Flow<Auth>

    suspend fun putEncryptedKey(string: String)
    suspend fun putPublicIvKey(string: String)
    suspend fun putUserId(string: String)
    suspend fun putApiKey(string: String)
    @Singleton

    class BaseD @Inject constructor(private val application: Application) : DataStoreWrapper {

        private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "keys")

        private val encryptedKey = stringPreferencesKey(ENCRYPTED_KEY)
        private val publicIvKey = stringPreferencesKey(PUBLIC_IV)
        private val userId = stringPreferencesKey("userid")
        private val apiKey = stringPreferencesKey("APIkey")

        override suspend fun authFlow() = flow {
            application.dataStore.data.collect {
                emit(
                    Auth(
                        it[encryptedKey] ?: "",
                        it[publicIvKey] ?: "",
                        it[userId] ?: "",
                        it[apiKey] ?: ""
                    )
                )
            }
        }

        override suspend fun putEncryptedKey(string: String) {
            application.dataStore.edit { keys ->
                keys[encryptedKey] = string
            }
        }

        override suspend fun putPublicIvKey(string: String) {
            application.dataStore.edit { keys ->
                keys[publicIvKey] = string
            }
        }

        override suspend fun putUserId(string: String) {
            application.dataStore.edit { keys ->
                keys[userId] = string
            }
        }

        override suspend fun putApiKey(string: String) {
            application.dataStore.edit { keys ->
                keys[apiKey] = string
            }
        }
    }
}


@Module
@InstallIn(SingletonComponent::class)
abstract class DataSrote {
    @Binds
    abstract fun bindDataSrote(impl: DataStoreWrapper.BaseD): DataStoreWrapper
}

data class Auth(
    val encryptedKey: String,
    val publicIvKey: String,
    val userId: String,
    val apiKey: String
)