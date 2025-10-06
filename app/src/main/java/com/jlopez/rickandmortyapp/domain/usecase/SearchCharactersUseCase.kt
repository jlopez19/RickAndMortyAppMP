package com.jlopez.rickandmortyapp.domain.usecase

import androidx.lifecycle.LiveData
import com.jlopez.rickandmortyapp.domain.repository.CharacterRepository
import javax.inject.Inject
import com.jlopez.rickandmortyapp.domain.model.Character
class SearchCharactersUseCase @Inject constructor(private val repo: CharacterRepository) {
    operator fun invoke(q: String): LiveData<List<Character>> = repo.search(q)
}