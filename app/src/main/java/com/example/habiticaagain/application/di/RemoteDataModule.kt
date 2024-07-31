package com.example.habiticaagain.application.di


import com.squareup.moshi.Moshi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Converter
import retrofit2.converter.moshi.MoshiConverterFactory


@Module
@InstallIn(SingletonComponent::class)
class RemoteDataModule {
   @Provides
    fun providesConverterFactory(moshi: Moshi): Converter.Factory {
        return MoshiConverterFactory.create(
            moshi,
        ).asLenient()
    }
    @Provides
    fun providesMoshi(): Moshi {
        return Moshi.Builder().build()
    }

}