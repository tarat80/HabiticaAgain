package com.example.habiticaagain.data.dataremote

import com.example.habiticaagain.data.dataremote.modelsRemote.user.User
import com.example.habiticaagain.data.dataremote.auth.UserAuth
import com.example.habiticaagain.data.dataremote.auth.UserAuthSocial
import com.example.habiticaagain.data.dataremote.modelsRemote.content.ContentResult
import com.google.gson.JsonObject
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {
    @POST("user/auth/local/login")
    suspend fun auth(@Body userAuth: UserAuth) : HabitResponse<UserAuthResponse>

    @POST("user/auth/local/register")
    suspend fun registerUser(
        @Body auth: UserAuth,
    ): HabitResponse<UserAuthResponse>

    @POST("user/auth/local/login")
    suspend fun connectLocal(
        @Body auth: UserAuth,
    ): HabitResponse<UserAuthResponse?>

    @POST("user/auth/social")
    suspend fun connectSocial(
        @Body auth: UserAuthSocial,
    ): HabitResponse<UserAuthResponse>

    @DELETE("user/auth/social/{network}")
    suspend fun disconnectSocial(
        @Path("network") network: String,
    ): HabitResponse<Void>

    @GET("user/")
    suspend fun getUser(): HabitResponse<User>

    @GET("content")
    suspend fun getContent(
        @Query("language") language: String
    ): HabitResponse<ContentResult>

    @GET("user/anonymized/")
    suspend fun getContent2(): HabitResponse<JsonObject>

    companion object{
        const val BASE_URL ="https://habitica.com/api/v3/"
    }
}