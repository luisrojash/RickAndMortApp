package com.reto.tecnico.character.presentation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.reto.tecnico.character.domain.entities.CharacterUi
import com.reto.tecnico.character.presentation.component.CharacterItem
import com.reto.tecnico.common.presentation.ErrorState
import com.reto.tecnico.designsystem.BaseScreen
import com.reto.tecnico.designsystem.components.toolbar.ColoredCenteredTopBar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharacterScreen(
    navigateDetailCharacter: (String) -> Unit,
) {

    val viewModel = hiltViewModel<CharacterViewModel>()
    val state = viewModel.uiState.collectAsState().value
    val errorState by viewModel.errorState.collectAsState(initial = ErrorState.None)

    LaunchedEffect(viewModel.navigation) {
        viewModel.navigation.collect {
            when (it) {
                //Solo para ejecutar Acciones
                is CharacterNavigate.NavigateDetailCharacter -> navigateDetailCharacter(it.id)
            }
        }
    }

    BaseScreen(progress = state.showLoadingContent, errorState = errorState, onDismiss = {
        viewModel.hideDialog()
    }, onButtonClick = { _ ->
        viewModel.hideDialog()
    })
    CharacterContentScreen(
        state = state,
        onIntent = {
            viewModel.setIntent(it)
        },
        navigateDetailCharacter = {
            navigateDetailCharacter(it)
        }
    )

}

@Composable
fun CharacterContentScreen(
    state: CharacterState,
    onIntent: (CharacterIntent) -> Unit,
    navigateDetailCharacter: (String) -> Unit
) {

    Scaffold(
        topBar = {
            ColoredCenteredTopBar(
                title = "Mis Lisstado",
                onBack = {}
            )
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                items(state.characterList) { character ->
                    CharacterItem(character = character, onClickItem = { data ->
                        navigateDetailCharacter(data.id)
                    })
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}

@Composable
@Preview
fun CharacterScreenPreview() {
    CharacterContentScreen(
        state = CharacterState(
            showLoadingContent = false,
            characterList = listOf(
                CharacterUi(
                    id = "1",
                    image = "",
                    name = "Ejemplo 1",
                    species = "zasd",
                    gender = "saasdad"
                )
            )
        ),
        onIntent = {},
        navigateDetailCharacter = {
        }
    )
}
