package com.reto.tecnico.character.domain.entities

data class CharacterUi(
    val id: String,
    val image: String,
    val name: String,
    val ki: String,
    val gender: String
)

data class CharacterListUi(
    val characterList: List<CharacterUi>
)
