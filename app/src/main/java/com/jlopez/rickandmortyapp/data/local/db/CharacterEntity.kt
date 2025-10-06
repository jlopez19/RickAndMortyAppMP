package com.jlopez.rickandmortyapp.data.local.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "characters")
data class CharacterEntity(
    @PrimaryKey val id: Int, // para remotos. Locales negativos (id<0)
    val name: String,
    val status: String,
    val species: String,
    val type: String,
    val gender: String,
    val originName: String,
    val locationName: String,
    val image: String,
    val episodes: List<String>,
    val remote: Boolean, // true si viene del API
    val createdAt: Long, // timestamp local para ordenamientos
    val tags: List<String> // bonus: etiquetas
)