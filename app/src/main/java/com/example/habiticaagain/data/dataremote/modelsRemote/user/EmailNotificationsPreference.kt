package com.example.habiticaagain.data.dataremote.modelsRemote.user




data class EmailNotificationsPreference (
    val unsubscribeFromAll: Boolean = false,
    val invitedParty: Boolean = false,
    val invitedQuest: Boolean = false,
    val majorUpdates: Boolean = false,
    val wonChallenge: Boolean = false,
    val invitedGuild: Boolean = false,
    val newPM: Boolean = false,
    val questStarted: Boolean = false,
    val giftedGems: Boolean = false,
    val giftedSubscription: Boolean = false,
    val subscriptionReminders: Boolean = false,
    val onboarding: Boolean = false,
    val kickedGroup: Boolean = false,
    val contentRelease: Boolean = false
)
