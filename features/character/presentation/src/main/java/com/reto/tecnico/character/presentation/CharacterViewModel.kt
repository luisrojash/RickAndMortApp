package com.reto.tecnico.character.presentation


import android.util.Log
import com.reto.tecnico.character.domain.entities.CharacterListUi
import com.reto.tecnico.character.domain.usecase.CharacterUseCase
import com.reto.tecnico.common.presentation.BaseViewModel
import com.reto.tecnico.common.presentation.ErrorState
import com.reto.tecnico.common.presentation.executeTask
import com.reto.tecnico.domain.Failure
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject


@HiltViewModel
class CharacterViewModel @Inject constructor(
    private val characterUseCase: CharacterUseCase,
) : BaseViewModel<CharacterState, CharacterIntent, CharacterNavigate>() {


    override fun createInitialState() = CharacterState()

    override suspend fun handleIntent(intent: CharacterIntent) {}

    init {
        initService()
    }

    private fun initService() {
        showLoadingButton()
        executeTask(
            onSuccess = ::onCharacterSuccess,
            onFailure = ::onCharacterError
        ) {
            characterUseCase.invoke()
        }
    }

    fun onCharacterSuccess(characterListUi: CharacterListUi) {
        hideLoadingButton()
        setUiState {
            copy(
                characterList = characterListUi.characterList
            )
        }
    }


    private fun onCharacterError(failure: Failure) {
        hideLoadingButton()
        setErrorState(
            error = ErrorState.Dialog(
                title = "En estos momentos , no estamos disponibles"
            )
        )
    }

    private fun showLoadingButton() {
        setUiState {
            copy(
                showLoadingContent = true
            )
        }
    }

    private fun hideLoadingButton() {
        setUiState {
            copy(
                showLoadingContent = false
            )
        }
    }

}