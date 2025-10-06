package com.jlopez.rickandmortyapp.data.local.db

import androidx.room.TypeConverter

class Converters {
    @TypeConverter
    fun listToString(list: List<String>?): String = list?.joinToString("|") ?: ""
    @TypeConverter fun stringToList(str: String): List<String> = if (str.isBlank()) emptyList() else str.split("|")
}