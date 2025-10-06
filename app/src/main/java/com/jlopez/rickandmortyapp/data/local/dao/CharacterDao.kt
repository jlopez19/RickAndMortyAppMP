package com.jlopez.rickandmortyapp.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.jlopez.rickandmortyapp.data.local.db.CharacterEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CharacterDao {
    @Query("SELECT * FROM characters ORDER BY createdAt DESC")
    fun observeAll(): Flow<List<CharacterEntity>>


    @Query("SELECT * FROM characters WHERE name LIKE '%' || :q || '%' OR species LIKE '%' || :q || '%' OR gender LIKE '%' || :q || '%' ORDER BY createdAt DESC")
    fun search(q: String): Flow<List<CharacterEntity>>


    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(items: List<CharacterEntity>)


    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(item: CharacterEntity)


    @Query("UPDATE characters SET name=:newName WHERE id=:id")
    suspend fun updateName(id: Int, newName: String)


    @Query("DELETE FROM characters WHERE id=:id")
    suspend fun delete(id: Int)
}