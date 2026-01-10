package com.reto.tecnico.characterdetail.presentation

import androidx.lifecycle.SavedStateHandle
import com.reto.tecnico.characterdetail.domain.usecase.CharacterDetailUseCase
import com.reto.tecnico.common.presentation.BaseViewModel
import com.reto.tecnico.common.presentation.ErrorState
import com.reto.tecnico.common.presentation.executeTask
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject


@HiltViewModel
class CharacterDetailViewModel @Inject constructor(
    private val characterDetailUseCase: CharacterDetailUseCase,
    private val savedStateHandle: SavedStateHandle
) : BaseViewModel<CharacterDetailState, CharacterDetailIntent, CharacterDetailNavigate>() {

    override fun createInitialState() = CharacterDetailState()

    override suspend fun handleIntent(intent: CharacterDetailIntent) {
        when (intent) {
            is CharacterDetailIntent.GotoPassingArguments -> {
                initPassingData()
            }

            is CharacterDetailIntent.OnBackPressed -> {
                goNavigation(CharacterDetailNavigate.OnBackPressed)
            }
        }
    }

    private fun initPassingData() {
        val userId = savedStateHandle.get<String>("arg_start_id_user").orEmpty()
        initService(userId)
    }


    private fun initService(userId: String) {
        showLoadingButton()

        executeTask(
            onSuccess = {
                hideLoadingButton()
                 setUiState {
                     copy(
                         characterDetail = it
                     )
                 }
            },
            onFailure = {
                hideLoadingButton()
                setErrorState(
                    error = ErrorState.Dialog(
                        title = "En estos momentos , no estamos disponibles",
                        actionCode = "ACEPTAR",
                        doOnAction = {
                            goNavigation(CharacterDetailNavigate.OnBackPressed)
                        }
                    )
                )
            }
        ) {
            characterDetailUseCase.invoke(userId)
        }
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