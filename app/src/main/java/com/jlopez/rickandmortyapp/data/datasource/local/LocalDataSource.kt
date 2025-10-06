package com.jlopez.rickandmortyapp.data.datasource.local

import com.jlopez.rickandmortyapp.data.local.dao.CharacterDao
import com.jlopez.rickandmortyapp.data.local.db.CharacterEntity
import javax.inject.Inject

import kotlinx.coroutines.flow.Flow

class LocalDataSource @Inject constructor(private val dao: CharacterDao) {
    fun observeAll(): Flow<List<CharacterEntity>> = dao.observeAll()
    fun search(q: String): Flow<List<CharacterEntity>> = dao.search(q)
    suspend fun saveAll(list: List<CharacterEntity>) = dao.upsertAll(list)
    suspend fun save(item: CharacterEntity) = dao.upsert(item)
    suspend fun updateName(id: Int, name: String) = dao.updateName(id, name)
    suspend fun delete(id: Int) = dao.delete(id)
}