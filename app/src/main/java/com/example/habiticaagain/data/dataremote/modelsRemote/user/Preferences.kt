package com.example.habiticaagain.data.dataremote.modelsRemote.user

import com.google.gson.annotations.SerializedName


data class Preferences(
    val hair: com.example.habiticaagain.data.dataremote.modelsRemote.user.Hair? = null,
    val suppressModals: com.example.habiticaagain.data.dataremote.modelsRemote.user.SuppressedModals? = null,
    val costume: Boolean = false,
    @SerializedName("disableClasses")
    val disableClasses: Boolean = false,
    @SerializedName("sleep")
    val sleep: Boolean = false,
    val dailyDueDefaultView: Boolean = false,
    val automaticAllocation: Boolean = false,
    val allocationMode: String? = null,
    val shirt: String? = null,
    val skin: String? = null,
    val size: String? = null,
    val background: String? = null,
    val chair: String? = null,
    val language: String? = null,
    val sound: String? = null,
    val dayStart: Int = 0,
    val timezoneOffset: Int = 0,
    val timezoneOffsetAtLastCron: Int = 0,
    val pushNotifications: com.example.habiticaagain.data.dataremote.modelsRemote.user.PushNotificationsPreference? = null,
    val emailNotifications: com.example.habiticaagain.data.dataremote.modelsRemote.user.EmailNotificationsPreference? = null,
    val autoEquip: Boolean = true,
    val tasks: com.example.habiticaagain.data.dataremote.modelsRemote.user.UserTaskPreferences? = null,
)
