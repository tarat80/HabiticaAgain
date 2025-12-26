package com.example.habiticaagain.application.di

import android.app.Application
import androidx.room.Room
import com.example.habiticaagain.data.localdatabase.UserDataBase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class LocalDataModule {

    @Provides
    @Singleton
    fun provideDB(application: Application) = Room
        .databaseBuilder(
            application,
            UserDataBase::class.java, "users.db"
        )
        .fallbackToDestructiveMigration()
        .build()

    @Provides
    @Singleton
    fun provideUserDao(room: UserDataBase) = room
        .userDao()

    @Provides
    @Singleton
    fun provideInvDao(room: UserDataBase) = room
        .inventoryDao()

    @Provides
    @Singleton
    fun provideCashDao(room: UserDataBase) = room
        .cashingContentDao()

    @Provides
    @Singleton
    fun provideReadDao(room: UserDataBase) = room
        .readingContentDao()
}