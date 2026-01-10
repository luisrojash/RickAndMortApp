package com.reto.tecnico.character.presentation

import com.reto.tecnico.character.domain.entities.CharacterUi
import com.reto.tecnico.common.presentation.ErrorState


data class CharacterState(
    var errorState: ErrorState = ErrorState.None,
    var showLoadingContent: Boolean = false,
    val characterList: List<CharacterUi> = listOf()
)