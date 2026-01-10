package com.reto.tecnico.character.domain.usecase

import com.reto.tecnico.character.domain.repository.CharacterRepository


class CharacterUseCase(private val repository: CharacterRepository) {
    suspend operator fun invoke() = repository.getListCharacter()
}