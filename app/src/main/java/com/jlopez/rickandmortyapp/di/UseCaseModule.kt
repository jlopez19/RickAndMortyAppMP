package com.jlopez.rickandmortyapp.di

import com.jlopez.rickandmortyapp.domain.repository.CharacterRepository
import com.jlopez.rickandmortyapp.domain.usecase.CreateCharacterUseCase
import com.jlopez.rickandmortyapp.domain.usecase.DeleteCharacterUseCase
import com.jlopez.rickandmortyapp.domain.usecase.EditCharacterUseCase
import com.jlopez.rickandmortyapp.domain.usecase.ObserveCharactersUseCase
import com.jlopez.rickandmortyapp.domain.usecase.SearchCharactersUseCase
import com.jlopez.rickandmortyapp.domain.usecase.SortCharactersUseCase
import com.jlopez.rickandmortyapp.domain.usecase.SyncNextPageUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {
    @Provides
    fun provideObserve(repo: CharacterRepository) = ObserveCharactersUseCase(repo)
    @Provides fun provideSearch(repo: CharacterRepository) = SearchCharactersUseCase(repo)
    @Provides fun provideCreate(repo: CharacterRepository) = CreateCharacterUseCase(repo)
    @Provides fun provideEdit(repo: CharacterRepository) = EditCharacterUseCase(repo)
    @Provides fun provideDelete(repo: CharacterRepository) = DeleteCharacterUseCase(repo)
    @Provides fun provideSync(repo: CharacterRepository) = SyncNextPageUseCase(repo)
    @Provides fun provideSort() = SortCharactersUseCase()
}