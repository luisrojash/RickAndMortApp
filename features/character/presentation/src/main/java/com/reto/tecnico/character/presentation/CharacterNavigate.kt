package com.reto.tecnico.character.presentation

sealed interface CharacterNavigate {

    data class NavigateDetailCharacter(val id: String) : CharacterNavigate
}