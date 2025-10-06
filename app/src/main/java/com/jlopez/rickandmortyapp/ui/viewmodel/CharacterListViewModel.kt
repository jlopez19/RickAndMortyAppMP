package com.jlopez.rickandmortyapp.ui.viewmodel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MediatorLiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import com.jlopez.rickandmortyapp.domain.model.Character
import com.jlopez.rickandmortyapp.domain.usecase.ObserveCharactersUseCase
import com.jlopez.rickandmortyapp.domain.usecase.SearchCharactersUseCase
import com.jlopez.rickandmortyapp.domain.usecase.CreateCharacterUseCase
import com.jlopez.rickandmortyapp.domain.usecase.EditCharacterUseCase
import com.jlopez.rickandmortyapp.domain.usecase.DeleteCharacterUseCase
import com.jlopez.rickandmortyapp.domain.usecase.SyncNextPageUseCase
import com.jlopez.rickandmortyapp.domain.usecase.SortCharactersUseCase

@HiltViewModel
class CharacterListViewModel @Inject constructor(
    private val observe: ObserveCharactersUseCase,
    private val search: SearchCharactersUseCase,
    private val createUC: CreateCharacterUseCase,
    private val editUC: EditCharacterUseCase,
    private val deleteUC: DeleteCharacterUseCase,
    private val syncUC: SyncNextPageUseCase,
    private val sortUC: SortCharactersUseCase
) : ViewModel() {


    private val query = MutableLiveData("")
    private val sort = MutableLiveData(SortCharactersUseCase.Mode.BY_DATE_DESC)


    // Fuente reactiva: si hay query usamos search, sino observe
    val characters: LiveData<List<Character>> = MediatorLiveData<List<Character>>().apply {
        fun refresh() {
            val q = query.value.orEmpty()
            val base: LiveData<List<Character>> = if (q.isBlank()) observe() else search(q)
            addSource(base) { list -> value = sortUC(list, sort.value!!) }
        }
        addSource(query) { refresh() }
        addSource(sort) { refresh() }
        refresh()
    }


    fun onQueryChange(text: String) { query.value = text }
    fun onSortChange(mode: SortCharactersUseCase.Mode) { sort.value = mode }


    fun syncNextPage() = viewModelScope.launch { syncUC() }


    fun createLocal(name: String, species: String, gender: String, image: String?, tags: List<String>) =
        viewModelScope.launch {
            val new = Character(
                id = 0,
                name = name,
                status = "Unknown",
                species = species,
                type = "",
                gender = gender,
                originName = "Custom",
                locationName = "Custom",
                image = image ?: "",
                episodes = emptyList(),
                remote = false,
                createdAt = 0L,
                tags = tags
            )
            createUC(new)
        }


    fun editName(id: Int, newName: String) = viewModelScope.launch { editUC(id, newName) }
    fun delete(id: Int) = viewModelScope.launch { deleteUC(id) }
}