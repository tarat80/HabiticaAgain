package com.example.habiticaagain.presentation

import kotlinx.serialization.Serializable

interface Nav {
    //outer layer
    @Serializable
    object IntroFirst : Nav

    @Serializable
    object IntroSecond : Nav

    @Serializable
    object IntroThird : Nav

    @Serializable
    object Login : Nav

    @Serializable
    object Authorized : Nav

    //inside Authorized
    @Serializable
    object Tasks : Nav

    @Serializable
    object Settings : Nav

    @Serializable
    object Notifications : Nav

    @Serializable
    object Messages : Nav

    @Serializable
    object Skills : Nav

    @Serializable
    object Stats : Nav

    @Serializable
    object Achievements : Nav

    @Serializable
    object Market : Nav

    @Serializable
    object Quests : Nav

    @Serializable
    object Customizations : Nav

    @Serializable
    object SeasonalShop : Nav

    @Serializable
    object TimeTravelers : Nav

    @Serializable
    object CustomizeAvatar : Nav

    @Serializable
    object Equipment : Nav

    @Serializable
    object Items : Nav

    @Serializable
    object PetsMounts : Nav

    @Serializable
    object PurchaseGems : Nav

    @Serializable
    object Subscription : Nav

    @Serializable
    object Party : Nav

    @Serializable
    object Challenges : Nav

    @Serializable
    object News : Nav

    @Serializable
    object Support : Nav

    @Serializable
    object About : Nav

    @Serializable
    object Exit : Nav

}