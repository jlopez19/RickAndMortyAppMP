package com.jlopez.rickandmortyapp.data.datasource.remote

import com.jlopez.rickandmortyapp.data.remote.api.RickAndMortyApi
import com.jlopez.rickandmortyapp.data.remote.dto.CharacterDto
import com.jlopez.rickandmortyapp.data.remote.dto.CharacterPageDto
import javax.inject.Inject


class RemoteDataSource @Inject constructor(private val api: RickAndMortyApi) {
    suspend fun fetchPage(page: Int?): CharacterPageDto = api.getCharacters(page)
    suspend fun fetchById(id: Int): CharacterDto = api.getCharacter(id)
}