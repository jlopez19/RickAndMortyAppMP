package com.jlopez.rickandmortyapp.di

import com.jlopez.rickandmortyapp.data.datasource.local.LocalDataSource
import com.jlopez.rickandmortyapp.data.datasource.remote.RemoteDataSource
import com.jlopez.rickandmortyapp.data.repository.CharacterRepositoryImpl
import com.jlopez.rickandmortyapp.domain.repository.CharacterRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {
    @Provides
    @Singleton
    fun provideCharacterRepository(remote: RemoteDataSource, local: LocalDataSource): CharacterRepository =
        CharacterRepositoryImpl(remote, local)
}