package com.example.habiticaagain.presentation.authorizedArea.tasksScreen.appHeader

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class BindsesH {
    @Binds
    abstract fun bindreph(headerRepositoryImpl: HeaderRepositoryImpl) : HeaderRepository

    @Binds
    abstract fun bindMapp(mapperImpl: MapperImpl) : Cargo.Mapper<HeaderState>
}