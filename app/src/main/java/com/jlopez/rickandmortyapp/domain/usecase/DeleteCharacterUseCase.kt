package com.jlopez.rickandmortyapp.domain.usecase

import com.jlopez.rickandmortyapp.domain.repository.CharacterRepository
import javax.inject.Inject
class DeleteCharacterUseCase @Inject constructor(private val repo: CharacterRepository) {
    suspend operator fun invoke(id: Int) = repo.delete(id)
}