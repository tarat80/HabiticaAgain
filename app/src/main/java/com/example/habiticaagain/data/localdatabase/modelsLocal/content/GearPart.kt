package com.example.habiticaagain.data.localdatabase.modelsLocal.content

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "gear_part")
data class GearPart(
    val specialClass : String?,
    val twoHanded: Boolean?,
    val season : String?,
    val text: String,
    val notes: String,
    val value: Int,
    val type: String,
    @PrimaryKey
    val key: String,
    val set: String,
    val klass: String,
    val index: String,
    val str: Int,
    val intelligence: Int,
    val per: Int,
    val con: Int,
    )
