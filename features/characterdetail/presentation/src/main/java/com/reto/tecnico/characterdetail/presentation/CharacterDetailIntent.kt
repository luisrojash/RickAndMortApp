package com.reto.tecnico.characterdetail.presentation

sealed class CharacterDetailIntent {

    data object GotoPassingArguments:CharacterDetailIntent()
    data object OnBackPressed:CharacterDetailIntent()
}