package com.example.habiticaagain.data.dataremote.modelsRemote.user




data class PushNotificationsPreference (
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
    val partyActivity: Boolean = false,
    val mentionParty: Boolean = false,
    val mentionJoinedGuild: Boolean = false,
    val mentionUnjoinedGuild: Boolean = false,
    val contentRelease: Boolean = false
)
