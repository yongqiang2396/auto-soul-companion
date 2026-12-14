package com.yongqiang.soulcompanion.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.yongqiang.soulcompanion.data.local.converter.Converters
import kotlinx.serialization.Serializable

@Entity(tableName = "memories")
@Serializable
data class MemoryEntity(
    @PrimaryKey
    val id: String,
    val type: String, // "chat", "event", "fact", "preference"
    val content: String,
    val metadataJson: String, // JSON string
    val timestamp: Long,
    val importance: Float = 1.0f
) {
    companion object {
        const val TYPE_CHAT = "chat"
        const val TYPE_EVENT = "event"
        const val TYPE_FACT = "fact"
        const val TYPE_PREFERENCE = "preference"
    }
}