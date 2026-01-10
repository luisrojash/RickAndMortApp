package com.reto.tecnico.character.infrastructure.repository.remote

import com.reto.tecnico.character.domain.entities.CharacterListUi
import com.reto.tecnico.character.domain.repository.CharacterRepository
import com.reto.tecnico.character.infrastructure.repository.CharacterApiService
import com.reto.tecnico.character.infrastructure.repository.response.toModel
import com.reto.tecnico.domain.Result
import com.reto.tecnico.networking.util.executeApiService


class CharacterRemote(private val apiService: CharacterApiService) :
    CharacterRepository {

    override suspend fun getListCharacter(): Result<CharacterListUi> {
        return executeApiService(
            api = { apiService.getAllCharacters() },
            transformInfrastructureToDomain = { it.toModel(it) }
        )
    }

}