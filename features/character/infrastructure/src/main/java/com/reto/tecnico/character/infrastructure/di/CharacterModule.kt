package com.reto.tecnico.character.infrastructure.di

import com.reto.tecnico.character.domain.repository.CharacterRepository
import com.reto.tecnico.character.domain.usecase.CharacterUseCase
import com.reto.tecnico.character.infrastructure.repository.CharacterApiService
import com.reto.tecnico.character.infrastructure.repository.remote.CharacterRemote
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
class CharacterModule {

    @Provides
    @Singleton
    fun provideApiService(retrofit: Retrofit): CharacterApiService =
        retrofit.create(CharacterApiService::class.java)

    @Provides
    @Singleton
    fun provideGetVersionAppRepository(apiService: CharacterApiService): CharacterRepository =
        CharacterRemote(apiService)

    @Provides
    @Singleton
    fun provideGetVersionAppUseCase(repository: CharacterRepository): CharacterUseCase =
        CharacterUseCase(repository)


}