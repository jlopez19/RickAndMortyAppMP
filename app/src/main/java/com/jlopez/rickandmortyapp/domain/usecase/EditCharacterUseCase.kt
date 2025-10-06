package com.jlopez.rickandmortyapp.domain.usecase

import com.jlopez.rickandmortyapp.domain.repository.CharacterRepository
import javax.inject.Inject
class EditCharacterUseCase @Inject constructor(private val repo: CharacterRepository) {
    suspend operator fun invoke(id: Int, newName: String) = repo.editName(id, newName)
}