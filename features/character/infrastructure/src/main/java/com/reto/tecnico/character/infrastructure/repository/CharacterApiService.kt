package com.reto.tecnico.character.infrastructure.repository

import com.reto.tecnico.character.infrastructure.repository.response.CharacterResponse
import retrofit2.Response
import retrofit2.http.GET

interface CharacterApiService {

    @GET("character")
    suspend fun getAllCharacters(): Response<CharacterResponse>
}