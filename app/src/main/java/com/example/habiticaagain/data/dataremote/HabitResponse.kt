package com.example.habiticaagain.data.dataremote



data class HabitResponse<T> (
    val data: T? = null,
   // var notifications: List<Notification>? = null,
    val success: Boolean? = null,
    val message: String? = null
)
