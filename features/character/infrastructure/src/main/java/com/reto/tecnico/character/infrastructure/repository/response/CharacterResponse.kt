package com.reto.tecnico.character.infrastructure.repository.response

import com.google.gson.annotations.SerializedName
import com.reto.tecnico.character.domain.entities.CharacterListUi
import com.reto.tecnico.character.domain.entities.CharacterUi


data class CharacterResponse(
    @SerializedName("results")
    val items: List<CharacterDataResponse> = listOf()
)
data class CharacterDataResponse(
    @SerializedName("id")
    val id: String? = null,
    @SerializedName("name")
    val name: String? = null,
    @SerializedName("species")
    val species: String? = null,
    @SerializedName("gender")
    val gender: String? = null,
    @SerializedName("image")
    val image: String? = null
)

fun CharacterDataResponse?.toModel(it: CharacterDataResponse) = CharacterUi(
    id = it.id.orEmpty(),
    name = it.name.orEmpty(),
    species = it.species.orEmpty(),
    gender = it.gender.orEmpty(),
    image = it.image.orEmpty()
)

fun CharacterResponse?.toModel(response: CharacterResponse) = CharacterListUi(
    characterList = response.items.map {
        it.toModel(it)
    }
)
