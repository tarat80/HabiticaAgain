package com.example.habiticaagain.data.dataremote

import android.content.Context
import com.example.habiticaagain.data.localStore.DataStoreWrapper

import com.squareup.moshi.Moshi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Converter
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import java.io.IOException
import java.security.KeyStore
import java.security.KeyStoreException
import java.security.NoSuchAlgorithmException
import java.security.cert.CertificateException
import javax.inject.Singleton
/*
@Module
@InstallIn(SingletonComponent::class)
class RemoteDataModule {

        @Singleton
        @Provides
        fun provideClient(context: Context, hostConfig: HostConfig): OkHttpClient {
            val cacheSize: Long = 10 * 1024 * 1024 // 10 MB
            val cache = Cache(File(context.cacheDir, "http_cache"), cacheSize)
            val userAgent = System.getProperty("http.agent")
            val calendar = GregorianCalendar()
            val timeZone = calendar.timeZone
            val timezoneOffset =
                -TimeUnit.MINUTES.convert(
                    timeZone.getOffset(calendar.timeInMillis).toLong(),
                    TimeUnit.MILLISECONDS,
                )
            val logging = HttpLoggingInterceptor()
            //   if (BuildConfig.DEBUG) {
            // logging.level = HttpLoggingInterceptor.Level.BODY
            //     }
            return OkHttpClient.Builder()
                .cache(cache)
                .addNetworkInterceptor { chain ->
                    val original = chain.request()
                    var builder: Request.Builder = original.newBuilder()
                    if (hostConfig.hasAuthentication()) {
                        builder = builder
                            .header("x-api-key", hostConfig.apiKey)
                            .header("x-api-user", hostConfig.userID)
                    }
                    builder = builder.header("x-client", "habitica-android")
                        .header("x-user-timezoneOffset", timezoneOffset.toString())
                    userAgent?.let {
                        builder = builder.header("user-agent", userAgent)
                    }
                    if (hostConfig.stagingKey.isNotEmpty()) {
                        builder = builder.header("Authorization", "Basic " + hostConfig.stagingKey)
                    }
                    val request = builder.method(original.method, original.body).build()
                    //   val lastAPICallURL = original.url.toString() Used to log errors in Analytics
                    val response = chain.proceed(request)
                    if (response.isSuccessful) {
                        //there was request to activity remove error about connection
                        return@addNetworkInterceptor response
                    } else {
                        if (response.code in 400..599) {
                            when (response.code) {
                                404 -> {
                                    return@addNetworkInterceptor response
                                }

                                else -> {
                                    return@addNetworkInterceptor response.newBuilder()
                                        .header("Cache-Control", "no-store").build()
                                }
                            }
                        } else return@addNetworkInterceptor response
                    }
                }
                .addInterceptor(logging)
                .readTimeout(2400, TimeUnit.SECONDS)
                .build()
        }

        @Provides
        @Singleton
        fun provideApiService(
            converter: Converter.Factory,
            hostConfig: HostConfig,
            client: OkHttpClient
        ): ApiService {

            return Retrofit.Builder()
                .client(client)
                .baseUrl(server.toString())
                .addConverterFactory(converter)
                .build().create(ApiService::class.java)
        }


    @Provides
    fun providesHostConfig(
        datastoreWrapper: DataStoreWrapper,
        keyHelper: KeyHelper?,
        @ApplicationContext context: Context,
    ): HostConfig {
        return HostConfig(datastoreWrapper, keyHelper, context)
    }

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

    @Provides
    fun provideKeyStore(): KeyStore? {
        try {
            val keyStore = KeyStore.getInstance("AndroidKeyStore")
            keyStore.load(null)
            return keyStore
        } catch (e: KeyStoreException) {
   //         HLogger.logException("KeyHelper", "Error initializing", e)
        } catch (e: CertificateException) {
   //         HLogger.logException("KeyHelper", "Error initializing", e)
        } catch (e: NoSuchAlgorithmException) {
   //         HLogger.logException("KeyHelper", "Error initializing", e)
        } catch (e: IOException) {
   //         HLogger.logException("KeyHelper", "Error initializing", e)
        }
        return null
    }

    @Provides
    fun provideKeyHelper(
        @ApplicationContext context: Context,
    //    sharedPreferences: SharedPreferences,
        keyStore: KeyStore?,
    ): KeyHelper? {
        return if (keyStore == null) {
            null
        } else {
            getInstance(context,  keyStore)
        }
    }


}*/