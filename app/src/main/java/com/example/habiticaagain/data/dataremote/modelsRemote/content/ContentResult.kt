package com.example.habiticaagain.data.dataremote.modelsRemote.content

import com.example.habiticaagain.data.dataremote.modelsRemote.content.contentappearances.ContentAppearances
import com.example.habiticaagain.data.dataremote.modelsRemote.content.contentfaq.ContentFaq
import com.example.habiticaagain.data.dataremote.modelsRemote.content.contentquest.ContentQuest
import com.example.habiticaagain.data.localdatabase.CashingContentDao
import com.example.habiticaagain.data.localdatabase.modelsLocal.content.BackGround
import com.example.habiticaagain.data.localdatabase.modelsLocal.content.SingleObjAndQuestions
import com.example.habiticaagain.data.localdatabase.modelsLocal.content.Spell
import com.example.habiticaagain.domain.mapper.ConvertibleTo
import com.google.gson.annotations.SerializedName

data class ContentResult(
    @SerializedName("spells")
    val spells: Map<String, Map<String, ContentSpell>>,
    @SerializedName("potion")
    val potion: ContentPotion,
    @SerializedName("armoire")
    val lootBox: ContentLootBox,
    @SerializedName("gear")
    val gear: ContentGear,
    @SerializedName("quests")
    val quests: Map<String, ContentQuest>,
    @SerializedName("eggs")
    val eggs: Map<String, ContentEgg>,
    @SerializedName("food")
    val food: Map<String, ContentFood>,
    @SerializedName("hatchingPotions")
    val hatchingPotions: Map<String, ContentHatchingPotion>,
    @SerializedName("petInfo")
    val petInfo: Map<String, ContentPet>,
    @SerializedName("mountInfo")
    val mountInfo: Map<String, ContentMount>,
    @SerializedName("special")
    val special: Map<String, ContentSpecial>,
    @SerializedName("appearances")
    val appearances: ContentAppearances,
    @SerializedName("backgrounds")
    val backgrounds: Map<String, Map<String, ContentBackground>>,
    @SerializedName("faq")
    val faq: ContentFaq
) : ConvertibleTo<List<SingleObjAndQuestions>> {

    override fun convertTo(): List<SingleObjAndQuestions> {
        val potion = this.potion
        val lootBox = this.lootBox
        val help = this.faq.stillNeedHelp
        val questions = this.faq.questions.map { qst ->
            SingleObjAndQuestions(
                type = "question",
                text = qst.question,
                notes = qst.web,
                value = 0,
                key = qst.heading
            )
        }
        return listOf(
            SingleObjAndQuestions(
                type = potion.type,
                text = potion.text,
                notes = potion.notes,
                value = potion.value,
                key = potion.key
            ),
            SingleObjAndQuestions(
                type = lootBox.type,
                text = lootBox.text,
                notes = "",
                value = lootBox.value,
                key = lootBox.key
            ),
            SingleObjAndQuestions(
                type = "stillNeeHelp",
                text = help.ios,
                notes = "",
                value = 0,
                key = "help_ios"
            ),
            SingleObjAndQuestions(
                type = "stillNeeHelp",
                text = help.web,
                notes = "",
                value = 0,
                key = "help_web"
            )
        ) + questions
    }


    suspend fun place(cashingContent: CashingContentDao){
        cashingContent.insertEggs(this.eggs.map { entry -> entry.value.convertTo() })
        cashingContent.insertFoods(this.food.map { entry -> entry.value.convertTo() })
        cashingContent.insertGearParts(this.gear.flat.map { entry -> entry.value.convertTo() })
        cashingContent.insertHatchingPots(this.hatchingPotions.map { entry -> entry.value.convertTo() })
        cashingContent.insertMounts(this.mountInfo.map { entry -> entry.value.convertTo() })
        cashingContent.insertPets(this.petInfo.map { entry -> entry.value.convertTo() })
        cashingContent.insertQuests(this.quests.map { entry -> entry.value.convertTo() })
        cashingContent.insertSpecials(this.special.map { entry -> entry.value.convertTo() })
        val spells = mutableListOf<Spell>()
        this.spells.forEach { mapS ->
            mapS.value.forEach { cSpell -> spells += cSpell.value.convert(mapS.key) }
        }
        cashingContent.insertSpells(spells)
        cashingContent.insertCustomizations(this.appearances.convertTo())
        val bgs = mutableListOf<BackGround>()
        this.backgrounds.forEach { mapB ->
            mapB.value.forEach { back -> bgs += back.value.toLocal() }
        }
        cashingContent.insertBackGrounds(bgs)
        cashingContent.insertSingleAndQuestions(this.convertTo())
    }
}








