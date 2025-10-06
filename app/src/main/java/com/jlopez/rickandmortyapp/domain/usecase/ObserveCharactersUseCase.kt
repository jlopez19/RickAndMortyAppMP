package com.jlopez.rickandmortyapp.domain.usecase

import androidx.lifecycle.LiveData
import com.jlopez.rickandmortyapp.domain.repository.CharacterRepository
import javax.inject.Inject
import com.jlopez.rickandmortyapp.domain.model.Character
class ObserveCharactersUseCase @Inject constructor(private val repo: CharacterRepository) {
    operator fun invoke(): LiveData<List<Character>> = repo.observeAll()
}