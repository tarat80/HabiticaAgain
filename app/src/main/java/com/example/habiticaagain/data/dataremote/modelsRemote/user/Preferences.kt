package com.example.habiticaagain.data.dataremote.modelsRemote.user

import com.google.gson.JsonObject
import com.google.gson.annotations.SerializedName


data class Preferences(
    val hair: Hair? = null,
    val emailNotifications: EmailNotificationsPreference? = null,
    val pushNotifications: PushNotifications,
    val suppressModals: SuppressedModals? = null,
    val tasks: UserTaskPreferences? = null,
    val language: String? = null,
    val dayStart: Int = 0,
    val size: String? = null,
    val hideHeader: Boolean,
    val skin: String,
    val shirt: String? = null,
    val timezoneOffset: Int = 0,
    val sound: String? = null,
    val chair: String? = null,
    val allocationMode: String? = null,
    val autoEquip: Boolean = true,
    val costume: Boolean = false,
    val dateFormat: String,
    @SerializedName("sleep")
    val sleep: Boolean = false,
    val stickyHeader: Boolean,
    @SerializedName("disableClasses")
    val disableClasses: Boolean = false,
    val newTaskEdit: Boolean,
    val dailyDueDefaultView: Boolean,
    val advancedCollapsed: Boolean,
    val toolBarCollapsed: Boolean,
    val reverseChatOrder: Boolean,
    val developerMode: Boolean,
    val displayInviteToPartyWhenPartyIs1: Boolean,
    val webhooks: JsonObject,
    val improvementCtegories: JsonObject,
    val background: String? = null,
    val timezoneOffsetAtLastCron: Int = 0,
    val automaticAllocation: Boolean = false,
)
