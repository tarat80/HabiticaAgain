package com.example.habiticaagain.data.localStore

import android.app.Application
import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

interface DataStoreWrapper {

    suspend fun authFlow(): Flow<Boolean?>

    suspend fun idFlow(): Flow<String>

    suspend fun lngFlow(): Flow<String>

    suspend fun setAuthorizationState(isAut: Boolean, id : String)

    @Singleton
    class BaseD @Inject constructor(
        private val application: Application
    ) : DataStoreWrapper {

        private val Context.dataStore: DataStore<Preferences> by
        preferencesDataStore(name = "state")

        private val isAuth = booleanPreferencesKey("isAuthorized")

        private val userId = stringPreferencesKey("userId")

        private val language = stringPreferencesKey("lng")

        override suspend fun authFlow() = flow {
            application.dataStore
                .data.collect { emit(it[isAuth]) }
        }

        override suspend fun idFlow(): Flow<String> =flow {
            application.dataStore
                .data.collect { emit(it[userId] ?:"") }
        }

        override suspend fun lngFlow(): Flow<String> = flow{
            application.dataStore
                .data.collect { emit(it[language] ?:"en") }
        }

        override suspend fun setAuthorizationState(isAut: Boolean, id : String) {
            application.dataStore.edit {
                it[isAuth] = isAut
                it[userId] =id
            }
        }
    }
}
