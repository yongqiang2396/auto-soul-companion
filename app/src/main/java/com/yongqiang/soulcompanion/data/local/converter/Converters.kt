package com.yongqiang.soulcompanion.data.local.converter

import androidx.room.TypeConverter
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

object Converters {
    private val json = Json { ignoreUnknownKeys = true }

    @TypeConverter
    fun mapToJson(map: Map<String, Any>?): String? {
        return map?.let { json.encodeToString(it) }
    }

    @TypeConverter
    fun jsonToMap(jsonString: String?): Map<String, Any>? {
        return jsonString?.let { json.decodeFromString(it) }
    }

    @TypeConverter
    fun listToJson(list: List<String>?): String? {
        return list?.let { json.encodeToString(it) }
    }

    @TypeConverter
    fun jsonToList(jsonString: String?): List<String>? {
        return jsonString?.let { json.decodeFromString(it) }
    }
}