package com.jlopez.rickandmortyapp.domain.usecase

import com.jlopez.rickandmortyapp.domain.repository.CharacterRepository
import javax.inject.Inject

import com.jlopez.rickandmortyapp.domain.model.Character
class CreateCharacterUseCase @Inject constructor(private val repo: CharacterRepository) {
    suspend operator fun invoke(character: Character) = repo.createLocal(character)
}