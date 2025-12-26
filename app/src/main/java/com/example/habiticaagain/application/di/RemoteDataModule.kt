package com.example.habiticaagain.application.di


import com.example.habiticaagain.data.dataremote.ApiService
import com.example.habiticaagain.data.dataremote.ApiService.Companion.BASE_URL
import com.google.gson.Gson
import com.squareup.moshi.Moshi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Converter
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.create
import javax.inject.Qualifier
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
class RemoteDataModule {
    @Singleton
    @Provides
    fun providesConverterFactory(moshi: Moshi): Converter.Factory {
        return MoshiConverterFactory.create(
            moshi,
        ).asLenient()
    }

    @Singleton
    @Provides
    fun providesMoshi(): Moshi {
        return Moshi.Builder().build()
    }

    @Singleton
    @Provides
    fun providesGson() : GsonConverterFactory = GsonConverterFactory.create()

    @Singleton
    @Provides
    @AuthRegisterApi
    fun providesAuthRegisterApi(
        @UnAuthInterceptorOkHttpClient okHttpClient:  OkHttpClient,
        gson: GsonConverterFactory
        ): ApiService {
        return Retrofit
            .Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(gson)
            .build().create()
    }

    @Singleton
    @Provides
    @LoggedApi
    fun providesLoggedApi(
        @LoggedInterceptorOkHttpClient okHttpClient:  OkHttpClient,
        gson: GsonConverterFactory
    ): ApiService {
        return Retrofit
            .Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(gson)
            .build().create()
    }
}


@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class LoggedApi

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class AuthRegisterApi