package com.jlopez.rickandmortyapp.data.remote.dto

import com.squareup.moshi.JsonClass

data class CharacterDto(
    val id: Int,
    val name: String,
    val status: String,
    val species: String,
    val type: String,
    val gender: String,
    val origin: SimpleRefDto,
    val location: SimpleRefDto,
    val image: String,
    val episode: List<String>,
    val url: String,
    val created: String
)