package com.example.habiticaagain.application.di

import com.example.habiticaagain.data.repository.LoginRepository
import com.example.habiticaagain.data.repository.LoginRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class Bindses {
    @Binds
    abstract fun bindLoginRe(loginRepositoryImpl: LoginRepositoryImpl)
    : LoginRepository

}