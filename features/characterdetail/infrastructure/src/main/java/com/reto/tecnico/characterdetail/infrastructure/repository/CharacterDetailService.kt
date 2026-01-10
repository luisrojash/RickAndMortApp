package com.reto.tecnico.characterdetail.infrastructure.repository

import com.reto.tecnico.characterdetail.infrastructure.repository.response.CharacterInfoResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface CharacterDetailService {

    @GET("character/{id}")
    suspend fun getCharacterDetail(
        @Path("id") id: Int
    ): Response<CharacterInfoResponse>
}
