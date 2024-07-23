package com.example.habiticaagain.data.dataremote.apiclient

import android.content.Context
import com.example.habiticaagain.data.EncryptedFileWrapper
import com.example.habiticaagain.data.localStore.DataStoreWrapper
import dagger.hilt.android.qualifiers.ApplicationContext
import okhttp3.Cache
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.logging.HttpLoggingInterceptor
import java.io.File
import java.util.GregorianCalendar
import java.util.concurrent.TimeUnit
import javax.inject.Inject

interface OkhttpWrapper {

    fun getOkhttpClient(isAuth : Boolean): OkHttpClient

    class Base @Inject constructor(
        @ApplicationContext private val context: Context,
        private val encrypted: EncryptedFileWrapper
    ): OkhttpWrapper {
        override fun getOkhttpClient(isAuth : Boolean): OkHttpClient {

            val logging = HttpLoggingInterceptor()

            val calendar = GregorianCalendar()
            val timeZone = calendar.timeZone
            val timezoneOffset =
                -TimeUnit.MINUTES.convert(
                    timeZone.getOffset(calendar.timeInMillis).toLong(),
                    TimeUnit.MILLISECONDS,
                )

            val cacheSize: Long = 10 * 1024 * 1024 // 10 MB

            val cache = Cache(File(context.cacheDir, "http_cache"), cacheSize)

            return OkHttpClient.Builder()
               .cache(cache)
               .addNetworkInterceptor { chain ->
                   val original = chain.request()
                   var builder: Request.Builder = original.newBuilder()
                   if (isAuth) {
                       encrypted.readEncryptedUnsafe()?.let {
                       builder =
                           builder
                               .header("x-api-key", it.dropLast(36))
                               .header("x-api-user", it.drop(36))
                       }
                   }
                   builder =
                       builder.header("x-client", "habitica-android")
                           .header("x-user-timezoneOffset", timezoneOffset.toString())
                   val request =
                       builder.method(original.method, original.body)
                           .build()
                   val response = chain.proceed(request)
                   if (response.isSuccessful) {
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
                       } else {
                           return@addNetworkInterceptor response
                       }
                   }
               }
               .addInterceptor(logging)
               .readTimeout(2400, TimeUnit.SECONDS)
               .build()
        }
    }
}