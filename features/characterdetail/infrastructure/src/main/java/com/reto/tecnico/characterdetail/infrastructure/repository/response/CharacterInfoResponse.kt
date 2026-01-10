package com.reto.tecnico.characterdetail.infrastructure.repository.response

import com.google.gson.annotations.SerializedName


data class CharacterInfoResponse(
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