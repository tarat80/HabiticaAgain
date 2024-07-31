package com.example.habiticaagain.data.dataremote.modelsRemote.user

import com.google.gson.annotations.SerializedName


data class Member(
    @SerializedName("_id")
    val id: String = "",
    val stats: com.example.habiticaagain.data.dataremote.modelsRemote.user.Stats? = null,
    val inbox: com.example.habiticaagain.data.dataremote.modelsRemote.user.Inbox? = null,
   // val preferences: MemberPreferences? = null,
   // val flags: MemberFlags? = null,
    val gemCount: Int = 0,
    val hourglassCount: Int = 0,
    val profile: com.example.habiticaagain.data.dataremote.modelsRemote.user.Profile? = null,
    val party: com.example.habiticaagain.data.dataremote.modelsRemote.user.UserParty? = null,
  //  val contributor: ContributorInfo? = null,
  //  val backer: Backer? = null,
    val balance: Double = 0.0,
  //  val authentication: Authentication? = null,
  //  val items: Items? = null,
  //  val costume: Outfit? = null,
  //  val equipped: Outfit? = null,
    val currentMount: String? = null,
    val currentPet: String? = null,
    val participatesInQuest: Boolean? = null,
    val loginIncentives: Int = 0,
)
