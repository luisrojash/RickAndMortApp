package com.reto.tecnico.character.presentation


import android.content.res.Resources
import android.util.Log
import com.reto.tecnico.common.presentation.BaseViewModel

import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlin.reflect.KFunction1


@HiltViewModel
class CharacterViewModel @Inject constructor(
    //private val characterUseCase: CharacterUseCase,
) : BaseViewModel<CharacterState, CharacterIntent, CharacterNavigate>() {


    override fun createInitialState() = CharacterState()

    override suspend fun handleIntent(intent: CharacterIntent) {}

    init {
       // initService()
    }

   /* private fun initService() {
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
                dragonBallList = characterListUi.characterList
            )
        }
    }


    private fun onCharacterError(failure: Failure) {
        hideLoadingButton()
        Log.i("CharacterViewModel", "$failure")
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
    }*/

}