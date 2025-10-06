package com.jlopez.rickandmortyapp.data.remote.api

import com.jlopez.rickandmortyapp.data.remote.dto.CharacterDto
import com.jlopez.rickandmortyapp.data.remote.dto.CharacterPageDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface RickAndMortyApi {
    @GET("character")
    suspend fun getCharacters(@Query("page") page: Int? = null): CharacterPageDto


    @GET("character/{id}")
    suspend fun getCharacter(@Path("id") id: Int): CharacterDto
}