package com.example.habiticaagain.data.dataremote.modelsRemote.user




data class EmailNotificationsPreference (
    val unsubscribeFromAll: Boolean,
    val invitedParty: Boolean,
    val invitedQuest: Boolean,
    val majorUpdates: Boolean,
    val wonChallenge: Boolean,
    val invitedGuild: Boolean,
    val newPM: Boolean,
    val questStarted: Boolean,
    val giftedGems: Boolean,
    val giftedSubscription: Boolean,
    val subscriptionReminders: Boolean,
    val onboarding: Boolean,
    val kickedGroup: Boolean,
    val contentRelease: Boolean
)
