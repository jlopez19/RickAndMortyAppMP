package com.jlopez.rickandmortyapp.domain.repository


import androidx.lifecycle.LiveData

import com.jlopez.rickandmortyapp.domain.model.Character
interface CharacterRepository {
    fun observeAll(): LiveData<List<Character>>
    fun search(q: String): LiveData<List<Character>>
    suspend fun createLocal(character: Character): Character
    suspend fun editName(id: Int, newName: String)
    suspend fun delete(id: Int)
    suspend fun syncNextPage(): Boolean // true si hubo nueva pagina
}