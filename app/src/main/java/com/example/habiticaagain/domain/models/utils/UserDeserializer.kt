package com.example.habiticaagain.domain.models.utils

import com.google.gson.annotations.SerializedName
import java.util.Date

/*

    @SerializedName("_id")
    val id: String,
    @SerializedName("_v")
    val versionNumber: Int,
    @SerializedName("balance")
    val balance: Double,
    @SerializedName("stats")
    val stats: Stats,
    @SerializedName("inbox")
    val inbox: Inbox,
    @SerializedName("permissions")
    val permissions: Permissions,
    @SerializedName("preferences")
    val preferences: Preferences,
    @SerializedName("profile")
    val profile: Profile,
    @SerializedName("party")
    val party: UserParty?,
    @SerializedName("purchased")
    val purchased: Purchases,
    @SerializedName("items")
    val items: Items, //есть спешиал итемс
    @SerializedName("auth")
    val authentication: Authentication,
    @SerializedName("flags")
    val flags: Flags,
    @SerializedName("contributor")
    val contributor: ContributorInfo,
    @SerializedName("backer")
    val backer: Backer,
    @SerializedName("invitations")
    val invitations: Invitations,
    @SerializedName("tags")
    val tags: List<Tag>,
    @SerializedName("tasksOrder")
    val tasksOrder: TasksOrder,
    @SerializedName("challenges")
    val challenges: List<String>,
    @SerializedName("pushDevices")
    val pushDevices: List<PushDevice>,
    @SerializedName("lastCron")
    val lastCron: Date,
    @SerializedName("needsCron")
    val needsCron: Boolean,
    @SerializedName("achievements")
    val achievements: Achievementss,
    @SerializedName("_ABTests")
    val abTests: List<ABTest>
)


data class ABTest(
    val name: String,
    val group: String
)

data class Achievementss(
    @SerializedName("streak")
    val streakCount: Int,
    @SerializedName("quests")
    val questAchievements: List<QuestAchievement>,
    @SerializedName("challenges")
    val challengeAchievements: List<String>
)

data class QuestAchievement(
    val questKey: String,
    val count: Int
)

data class UserParty(
    @SerializedName("quest")
    val quest: Quest
)

data class Purchases(
    @SerializedName("plan")
    val plan: Plan
)

data class Plan(
    @SerializedName("mysteryItems")
    val mysteryItem: MysteryItems
)


*/