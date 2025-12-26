package com.example.habiticaagain.data.dataremote.modelsRemote.user

import com.example.habiticaagain.data.localdatabase.modelsLocal.user.EquipOrCostumePart
import com.example.habiticaagain.data.localdatabase.modelsLocal.user.Owned
import com.example.habiticaagain.data.localdatabase.modelsLocal.user.UserFromBase
import com.example.habiticaagain.domain.mapper.ConvertibleTo
import com.google.gson.annotations.SerializedName
import java.util.Date


data class User(
//    @SerializedName("auth")
//    val auth: com.google.gson.JsonObject,
    @SerializedName("achievements")
    val achievements: com.google.gson.JsonObject,
    @SerializedName("backer")
    val backer: com.google.gson.JsonObject,
    @SerializedName("contributor")
    val contributor: com.google.gson.JsonObject,
    @SerializedName("permissions")
    val permissions: com.google.gson.JsonObject,
    @SerializedName("purchased")
    val purchased: com.google.gson.JsonObject,
    @SerializedName("flags")
    val flags: com.google.gson.JsonObject,
    @SerializedName("history")
    val history: com.google.gson.JsonObject,
    @SerializedName("items")
    val items: Items,
    val invitations: com.google.gson.JsonObject,
    val party: com.google.gson.JsonObject,
    @SerializedName("preferences")
    val preferences: Preferences,
    @SerializedName("profile")
    val profile: Profile,
    @SerializedName("stats")
    val stats: Stats,
    @SerializedName("inbox")
    val inbox: Inbox,
    @SerializedName("taskOrder")
    val taskOrder: TaskOrder,
    @SerializedName("_id")
    val idd: String,
    @SerializedName("_v")
    val versionNumber: Int,
    @SerializedName("balance")
    val balance: Double,
    @SerializedName("_subSignature")
    val subSignature: String,
    @SerializedName("challenges")
    val challenges: List<Any>,
//    @SerializedName("guilds")
//    val guilds: List<Any>,
    @SerializedName("loginIncentives")
    val loginIncentives: Int,
    @SerializedName("invitesSent")
    val invitesSent: Int,
    @SerializedName("pinnedItemsOrder")
    val pinnedItemsOrder: List<String>,
    @SerializedName("lastCron")
    val lastCron: Date?,
    @SerializedName("newMessages")
    val newMessages: com.google.gson.JsonObject,
    @SerializedName("notifications")
    val notifications: List<UsrNotification>,
    @SerializedName("tags")
    val tags: List<Tag>,
    @SerializedName("extra")
    val extra: com.google.gson.JsonObject,
    @SerializedName("pushDevices")
    val pushDevices: List<PushDevice>,
    @SerializedName("webhooks")
    val webhooks: List<Any>,
    @SerializedName("pinnedItems")
    val pinnedItems: List<PinnedItem>,
    @SerializedName("migration")
    val migration: String,
    @SerializedName("id")
    val id: String,
    @SerializedName("needsCron")
    val needsCron: Boolean
) : ConvertibleTo<UserFromBase> {
    override fun convertTo() =
        UserFromBase(
            id = id,
            displayName = profile.name,
            hp = stats.hp,
            maxHp = stats.maxHealth,
            exp = stats.exp,
            maxExp = stats.toNextLevel,
            mana = stats.mp,
            maxMana = stats.maxMP,
            rpgClass = stats.habitClass,
            level = stats.lvl,
            greenCrystals = (balance * 4).toInt(),
            habitGold = stats.gp.toInt(),
            constitution = stats.constitution,
            strength = stats.strength,
            per = stats.per,
            intelligence = stats.intelligence,
            points = stats.points
        )
}

fun User.retrieveOwned(): List<Owned> {
    return this.items.eggs.mapNotNull {
        Owned(
            userId = this.id,
            name = it.key,
            type = "egg",
            quantity = it.value,
        )
    } +
            this.items.food.mapNotNull {
                Owned(
                    userId = this.id,
                    name = it.key,
                    type = "food",
                    quantity = it.value,
                )
            } +
            this.items.hatchingPotions.mapNotNull {
                Owned(
                    userId = this.id,
                    name = it.key,
                    type = "hatching_potion",
                    quantity = it.value,
                )
            } +
            this.items.mounts.mapNotNull {
                Owned(
                    userId = this.id,
                    name = it.key,
                    type = "mount"
                )
            } +
            this.items.pets.mapNotNull {
                Owned(
                    userId = this.id,
                    name = it.key,
                    type = "pet",
                    trained = it.value
                )
            } +
            this.items.quests.mapNotNull {
                Owned(
                    userId = this.id,
                    name = it.key,
                    type = "quest",
                    quantity = it.value
                )
            }
}

fun User.retrieveAch(): Achievement {
    val temp = this.achievements

    val achievements = mutableMapOf<String, String>()
    val questAchievements = mutableMapOf<String, Int>()
    val challengeAchievements = mutableListOf<String>()

    temp.entrySet().forEach { entry ->
        if (entry.value.isJsonPrimitive) {
            achievements += (entry.key to entry.value.asString)
        }
    }
    if (temp.has("quests")) {
        temp.getAsJsonObject("quests").entrySet().forEach {
            questAchievements += (it.key to it.value.asInt)
        }
    }
    if (temp.has("challenges")) {
        temp.getAsJsonArray("challenges").forEach {
            challengeAchievements += it.asString
        }
    }
    return Achievement(
        questAchievements = questAchievements,
        challengeAchievements = challengeAchievements,
        listAch = achievements
    )
}

fun User.retrieveEquip(): List<EquipOrCostumePart> {
    return this.items.gear.equipped.map {
        EquipOrCostumePart(
            userId = this.id,
            itemName = it.value,
            itemSlot = it.key,
            isCostume = false
        )
    } + this.items.gear.costume.map {
        EquipOrCostumePart(
            userId = this.id,
            itemName = it.value,
            itemSlot = it.key,
            isCostume = true
        )
    }
}




