package com.reto.tecnico.characterdetail.presentation


sealed class CharacterDetailNavigate {
    data object OnBackPressed : CharacterDetailNavigate()
}