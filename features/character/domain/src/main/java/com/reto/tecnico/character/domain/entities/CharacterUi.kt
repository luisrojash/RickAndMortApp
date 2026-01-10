package com.reto.tecnico.character.domain.entities

data class CharacterUi(
    val id: String,
    val name: String,
    val species: String,
    val gender: String,
    val image: String
)
data class CharacterListUi(
    val characterList: List<CharacterUi>
)
