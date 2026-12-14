package com.yongqiang.soulcompanion.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable

@Entity(tableName = "configs")
@Serializable
data class ConfigEntity(
    @PrimaryKey
    val key: String,
    val valueJson: String
)