package com.reto.tecnico.character.domain.repository

import com.reto.tecnico.character.domain.entities.CharacterListUi
import com.reto.tecnico.domain.Result

interface CharacterRepository {
    suspend fun getListCharacter(): Result<CharacterListUi>
}