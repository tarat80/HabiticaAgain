package com.example.habiticaagain.data.dataremote



data class HabitResponse<T> (
    val data: T?,
   // var notifications: List<Notification>? = null,
    val success: Boolean?,
    val message: String?
)
