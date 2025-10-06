package com.jlopez.rickandmortyapp.data.remote.dto

import com.squareup.moshi.JsonClass

data class CharacterPageDto(val info: InfoDto, val results: List<CharacterDto>)