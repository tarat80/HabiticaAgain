package com.example.habiticaagain.data.dataremote.modelsRemote.content.contentfaq

import com.google.gson.annotations.SerializedName

data class ContentFaq(
    @SerializedName("questions")
    val questions : List<Question>,
    @SerializedName("stillNeedHelp")
    val stillNeedHelp: StillNeedHelp
)

