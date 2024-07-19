package com.example.habiticaagain.data.apiclient
/*
import android.content.Context
import com.example.habiticabobrkurwa.application.GSonFactoryCreator
import com.example.habiticabobrkurwa.data.api.ApiService
import com.example.habiticabobrkurwa.data.api.HabitResponse
import com.example.habiticabobrkurwa.data.api.auth.UserAuth
import com.example.habiticabobrkurwa.data.api.auth.UserAuthResponse
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.android.scopes.ViewModelScoped
import okhttp3.Cache
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Converter
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.io.File
import java.util.GregorianCalendar
import java.util.concurrent.TimeUnit
import javax.inject.Inject
@ViewModelScoped
class ApiClientImpl @Inject constructor(
    private val converter: Converter.Factory,
    @ApplicationContext private val context: Context
)  {
    private lateinit var retrofitAdapter: Retrofit

    private lateinit var apiService: ApiService

    private fun <T> processResponse(habitResponse: HabitResponse<T>): T? {
        return habitResponse.data
    }

    private suspend fun <T> process(apiCall: suspend () -> HabitResponse<T>): T? {
        try {
            return processResponse(apiCall())
        } catch (_: Throwable) {

        }
        return null
    }


    init {
        buildRetrofit()
    }

    private fun buildRetrofit() {
        val logging = HttpLoggingInterceptor()

        val userAgent = System.getProperty("http.agent")

        val calendar = GregorianCalendar()
        val timeZone = calendar.timeZone
        val timezoneOffset =
            -TimeUnit.MINUTES.convert(
                timeZone.getOffset(calendar.timeInMillis).toLong(),
                TimeUnit.MILLISECONDS,
            )

        val cacheSize: Long = 10 * 1024 * 1024 // 10 MB

        val cache = Cache(File(context.cacheDir, "http_cache"), cacheSize)

        val client =
            OkHttpClient.Builder()
                .cache(cache)
                .addNetworkInterceptor { chain ->
                    val original = chain.request()
                    var builder: Request.Builder = original.newBuilder()
                    /* if (this.hostConfig.hasAuthentication()) {
                        builder =
                            builder
                                .header("x-api-key", this.hostConfig.apiKey)
                                .header("x-api-user", this.hostConfig.userID)
                    }*/
                    builder =
                        builder.header("x-client", "habitica-android")
                            .header("x-user-timezoneOffset", timezoneOffset.toString())
             //       if (userAgent != null) {
               //         builder = builder.header("user-agent", userAgent)
             //       }
                    val request =
                        builder.method(original.method, original.body)
                            .build()

                    val response = chain.proceed(request)
                    if (response.isSuccessful) {

                        return@addNetworkInterceptor response
                    } else {
                        // Modify cache control for 4xx or 5xx range - effectively "do not cache", preventing caching of 4xx and 5xx responses
                        if (response.code in 400..599) {
                            when (response.code) {
                                404 -> {
                                    // The server is returning a 404 error, which means the requested resource was not found.
                                    // In this case - we want to actually cache the response, and handle it in the app
                                    // to prevent a niche HttpException/potential network crash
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

        val server = "https://habitica.com"

        retrofitAdapter =
            Retrofit.Builder()
                .client(client)
                .baseUrl(server)
                .addConverterFactory(converter)
                .build()

        this.apiService = retrofitAdapter.create(ApiService::class.java)
    }

    suspend fun registerUser(
     auth: UserAuth
    ): UserAuthResponse? {
        return process { this.apiService.registerUser(auth) }
    }

    suspend fun connectUser(
       auth: UserAuth
    ): String? {
        return process { this.apiService.connectLocal(auth) }
    }

    companion object {
        fun createGsonFactory(): GsonConverterFactory {
            return GSonFactoryCreator.create()
        }
    }
}

*/
