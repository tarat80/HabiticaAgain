package com.example.habiticaagain.data.localdatabase.modelsLocal.content

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.habiticaagain.data.dataremote.modelsRemote.content.contentappearances.ContentSet

@Entity(tableName = "avatar_customizations")
data class CustomizeAvatar(
    val type: String,
    val subtype: String?=null,
    @PrimaryKey
    val key : String,
    val price : Int,
    val text: String,
  //  val set: ContentSet?
)
