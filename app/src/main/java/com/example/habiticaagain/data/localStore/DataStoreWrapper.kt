package com.example.habiticaagain.data.localStore

import android.app.Application
import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

interface DataStoreWrapper {

    suspend fun authFlow(): Flow<Auth>

    suspend fun setAuthorState(boolean: Boolean)

    @Singleton
    class BaseD @Inject constructor(
        private val application: Application
    ) : DataStoreWrapper {

        private val Context.dataStore: DataStore<Preferences> by
        preferencesDataStore(name = "authorize_state")

        private val isAuth = booleanPreferencesKey("isAuthorized")

        override suspend fun authFlow() = flow {
            application.dataStore.data.collect {
                emit(
                    Auth(
                        it[isAuth] ?: false
                    )
                )
            }
        }

        override suspend fun setAuthorState(boolean: Boolean) {
            application.dataStore.edit { keys ->
                keys[isAuth] = boolean
            }
        }
    }
}


data class Auth(
    val isAuthorized: Boolean
)