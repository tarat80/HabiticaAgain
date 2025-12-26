package com.example.habiticaagain.data.dataremote.modelsRemote.user

data class PushNotifications(
    val unsubscribeFromAll :Boolean,
    val newPM:Boolean,
    val wonChallenge : Boolean,
    val giftedGems : Boolean,
    val giftedSubscription : Boolean,
    val invitedParty: Boolean,
    val invitedGuild: Boolean,
    val questStarted : Boolean,
    val invitedQuest : Boolean,
    val majorUpdates : Boolean,
    val mentionParty : Boolean,
    val mentionJoinedGuild: Boolean,
    val mentionUnjoinedGuild : Boolean,
    val partyActivity : Boolean,
    val contentRelease : Boolean
)
