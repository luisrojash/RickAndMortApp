package com.reto.tecnico.characterdetail.presentation

import com.reto.tecnico.characterdetail.domain.entities.CharacterDetailUi
import com.reto.tecnico.common.presentation.ErrorState

data class CharacterDetailState(
    var errorState: ErrorState = ErrorState.None,
    val showConnectivity: Boolean = false,
    var showLoadingContent: Boolean = false,
    val characterDetail: CharacterDetailUi? = null
)