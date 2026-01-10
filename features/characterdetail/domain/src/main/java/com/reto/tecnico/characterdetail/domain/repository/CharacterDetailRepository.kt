package com.reto.tecnico.characterdetail.domain.repository

import com.reto.tecnico.characterdetail.domain.entities.CharacterDetailUi
import com.reto.tecnico.domain.Result
interface CharacterDetailRepository {
    suspend fun getCharacterInfo(id: String): Result<CharacterDetailUi>
}