package com.example.habiticaagain.data.dataremote.modelsRemote.user

import com.example.habiticaagain.data.localdatabase.Egg
import com.example.habiticaagain.data.localdatabase.Food
import com.example.habiticaagain.data.localdatabase.HatchingPotion
import com.example.habiticaagain.data.localdatabase.Mount
import com.example.habiticaagain.data.localdatabase.Pet
import com.example.habiticaagain.data.localdatabase.InventoryQuest
import com.example.habiticaagain.data.localdatabase.UserFromBase
import com.example.habiticaagain.domain.mapper.ConvertibleTo
import com.google.gson.JsonElement
import com.google.gson.annotations.SerializedName
import kotlinx.serialization.json.JsonObject
import java.util.Date


data class User(
    @SerializedName("_id")
    val id: String = "",
    @SerializedName("_v")
    val versionNumber: Int = 0,
    @SerializedName("balance")
    val balance: Double = 0.toDouble(),
    @SerializedName("stats")
    val stats: Stats,
    @SerializedName("inbox")
    val inbox: Inbox,  //nothing
    @SerializedName("permissions")
    val permissions: Permissions,  //nothing
    @SerializedName("preferences")
    val preferences: Preferences,
    @SerializedName("lastCron")
    val lastCron: Date? = null,
    @SerializedName("needsCron")
    val needsCron: Boolean = false,
    @SerializedName("profile")
    val profile: Profile,
    @SerializedName("tags")
    val tags: List<Tag>,
    @SerializedName("items")
    val items: Items,
    @SerializedName("achievements")
    val achievements: com.google.gson.JsonObject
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
            level = stats.lvl.toString(),
            greenCrystals = (balance * 4).toInt(),
            habiticGold = stats.gp.toInt(),
            )
}

fun User.retrieveEggs(): List<Egg> {
    return this.items.eggs?.mapNotNull {
        Egg(
            userId = this.id,
            name = it.key,
            quantity = it.value
        )
    } ?: listOf()
}

fun User.retrieveFood(): List<Food> {
    return this.items.food?.mapNotNull {
        Food(
            userId = this.id,
            name = it.key,
            quantity = it.value
        )
    } ?: listOf()
}

fun User.retrieveHatchingPotions(): List<HatchingPotion> {
    return this.items.hatchingPotions?.mapNotNull {
        HatchingPotion(
            userId = this.id,
            name = it.key,
            quantity = it.value
        )
    } ?: listOf()
}

fun User.retrieveMounts(): List<Mount> {
    return this.items.mounts?.mapNotNull {
        Mount(
            userId = this.id,
            name = it.key,
            isOwned = it.value ?: false
        )
    } ?: listOf()
}

fun User.retrievePets(): List<Pet> {
    return this.items.pets?.mapNotNull {
        Pet(
            userId = this.id,
            name = it.key,
            trained = it.value
        )
    } ?: listOf()

}

fun User.retrieveQuests(): List<InventoryQuest> {
    return this.items.quests?.mapNotNull {
        InventoryQuest(
            userId = this.id,
            name = it.key,
            quantity = it.value
        )
    } ?: listOf()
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




