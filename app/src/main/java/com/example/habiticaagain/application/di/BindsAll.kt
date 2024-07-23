package com.example.habiticaagain.application.di

import com.example.habiticaagain.data.EncryptedFileWrapper
import com.example.habiticaagain.data.dataremote.apiclient.ApiClient
import com.example.habiticaagain.data.dataremote.apiclient.ApiClientImpl
import com.example.habiticaagain.data.dataremote.apiclient.NotificationsManager
import com.example.habiticaagain.data.dataremote.apiclient.NotificationsManagerImpl
import com.example.habiticaagain.data.dataremote.apiclient.OkhttpWrapper
import com.example.habiticaagain.data.localStore.DataStoreWrapper
import com.example.habiticaagain.data.repository.LoginRepository
import com.example.habiticaagain.data.repository.LoginRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class BindsAll {
    @Binds
    abstract fun bindLoginRe(
        loginRepositoryImpl: LoginRepositoryImpl
    ): LoginRepository

    @Binds
    abstract fun bindEncryptedFile(
        bs: EncryptedFileWrapper.Base
    ): EncryptedFileWrapper

    @Binds
    abstract fun bindDataStore(
        impl: DataStoreWrapper.BaseD
    ): DataStoreWrapper

    @Binds
    abstract fun bindOkhttp(
        impl: OkhttpWrapper.Base
    ): OkhttpWrapper

    @Binds
    abstract fun bindApiClient(
        impl: ApiClientImpl
    ): ApiClient

    @Binds
    abstract fun bindNotif(
        impl: NotificationsManagerImpl
    ): NotificationsManager
}
