package com.reto.tecnico.characterdetail.domain.usecase

import com.reto.tecnico.characterdetail.domain.repository.CharacterDetailRepository


class CharacterDetailUseCase(private val repository: CharacterDetailRepository) {
    suspend operator fun invoke(id: String) = repository.getCharacterInfo(id)
}