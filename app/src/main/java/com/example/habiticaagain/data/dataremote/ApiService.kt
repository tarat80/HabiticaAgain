package com.example.habiticaagain.data.dataremote

import com.example.habiticaagain.data.dataremote.auth.UserAuth
import com.example.habiticaagain.data.dataremote.auth.UserAuthSocial
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.POST
import retrofit2.http.Path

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
    ): HabitResponse<String?>

    @POST("user/auth/social")
    suspend fun connectSocial(
        @Body auth: UserAuthSocial,
    ): HabitResponse<UserAuthResponse>

    @DELETE("user/auth/social/{network}")
    suspend fun disconnectSocial(
        @Path("network") network: String,
    ): HabitResponse<Void>


    companion object{
        const val BASE_URL ="https://habitica.com/api/v3/"
    }
}