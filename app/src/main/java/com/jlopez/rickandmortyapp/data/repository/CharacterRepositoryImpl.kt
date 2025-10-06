package com.jlopez.rickandmortyapp.data.repository

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import com.jlopez.rickandmortyapp.data.datasource.local.LocalDataSource
import com.jlopez.rickandmortyapp.data.datasource.remote.RemoteDataSource
import com.jlopez.rickandmortyapp.data.local.db.CharacterEntity
import com.jlopez.rickandmortyapp.data.mapper.toDomain
import com.jlopez.rickandmortyapp.data.mapper.toEntity
import com.jlopez.rickandmortyapp.domain.repository.CharacterRepository
import javax.inject.Inject

import com.jlopez.rickandmortyapp.domain.model.Character
import kotlinx.coroutines.flow.map

class CharacterRepositoryImpl @Inject constructor(
    private val remote: RemoteDataSource,
    private val local: LocalDataSource,
): CharacterRepository {


    private var nextPage: Int? = 1


    override fun observeAll(): LiveData<List<Character>> =
        local.observeAll().map { it.map(CharacterEntity::toDomain) }.asLiveData()


    override fun search(q: String): LiveData<List<Character>> =
        local.search(q).map { it.map(CharacterEntity::toDomain) }.asLiveData()


    override suspend fun createLocal(character: Character): Character {
// id negativos para locales
        val localId = character.id.takeIf { it != 0 } ?: -(System.currentTimeMillis() / 1000).toInt()
        val created = character.copy(id = localId, remote = false, createdAt = System.currentTimeMillis())
        local.save(created.toEntity())
        return created
    }


    override suspend fun editName(id: Int, newName: String) {
        local.updateName(id, newName)
    }


    override suspend fun delete(id: Int) {
        local.delete(id)
    }


    @RequiresApi(Build.VERSION_CODES.O)
    override suspend fun syncNextPage(): Boolean {
        val page = nextPage ?: return false
        val pageDto = remote.fetchPage(page)
// parse next
        nextPage = pageDto.info.next?.substringAfter("page=")?.toIntOrNull()
        local.saveAll(pageDto.results.map { it.toEntity() })
        return true
    }
}