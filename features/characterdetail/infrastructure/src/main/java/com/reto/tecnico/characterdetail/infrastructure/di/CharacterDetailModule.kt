package com.reto.tecnico.characterdetail.infrastructure.di

import com.reto.tecnico.characterdetail.domain.repository.CharacterDetailRepository
import com.reto.tecnico.characterdetail.domain.usecase.CharacterDetailUseCase
import com.reto.tecnico.characterdetail.infrastructure.repository.CharacterDetailService
import com.reto.tecnico.characterdetail.infrastructure.repository.remote.CharacterDetailRemote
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
    fun provideApiService(retrofit: Retrofit): CharacterDetailService =
        retrofit.create(CharacterDetailService::class.java)

    @Provides
    @Singleton
    fun provideRepository(apiService: CharacterDetailService): CharacterDetailRepository =
        CharacterDetailRemote(apiService)

    @Provides
    @Singleton
    fun provideGetVersionAppUseCase(repository: CharacterDetailRepository): CharacterDetailUseCase =
        CharacterDetailUseCase(repository)


}