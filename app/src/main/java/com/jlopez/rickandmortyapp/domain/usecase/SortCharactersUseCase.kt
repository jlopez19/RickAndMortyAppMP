package com.jlopez.rickandmortyapp.domain.usecase

import javax.inject.Inject
import com.jlopez.rickandmortyapp.domain.model.Character
class SortCharactersUseCase @Inject constructor() {
    enum class Mode { BY_DATE_DESC, BY_NAME_ASC }
    operator fun invoke(items: List<Character>, mode: Mode): List<Character> = when(mode){
        Mode.BY_DATE_DESC -> items.sortedByDescending { it.createdAt }
        Mode.BY_NAME_ASC -> items.sortedBy { it.name.lowercase() }
    }
}