package com.jlopez.rickandmortyapp.di

import android.content.Context
import androidx.room.Room
import com.jlopez.rickandmortyapp.data.local.db.AppDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides @Singleton
    fun provideDb(@ApplicationContext ctx: Context): AppDatabase =
        Room.databaseBuilder(ctx, AppDatabase::class.java, "rick.db").build()


    @Provides
    fun provideCharacterDao(db: AppDatabase) = db.characterDao()
}