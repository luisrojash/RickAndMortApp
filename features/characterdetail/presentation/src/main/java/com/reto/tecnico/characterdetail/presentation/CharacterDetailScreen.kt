package com.reto.tecnico.characterdetail.presentation

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.rememberAsyncImagePainter
import com.reto.tecnico.characterdetail.presentation.component.CharacterInfoItem
import com.reto.tecnico.designsystem.BaseScreen
import com.reto.tecnico.designsystem.components.toolbar.ColoredCenteredTopBar

@Composable
fun CharacterDetailScreen(onBackPressed: () -> Unit) {
    val viewModel: CharacterDetailViewModel = hiltViewModel()
    val state by viewModel.uiState.collectAsState()

    LaunchedEffect(viewModel.navigation) {
        viewModel.navigation.collect {
            when (it) {
                //Solo para ejecutar Acciones
                is CharacterDetailNavigate.OnBackPressed -> onBackPressed()
            }
        }
    }
    CharacterDetailContent(
        state = state,
        onIntent = {
            viewModel.setIntent(it)
        }
    )


    BaseScreen(progress = state.showLoadingContent, errorState = state.errorState, onDismiss = {
        viewModel.hideDialog()
    }, onButtonClick = { _ ->
        viewModel.hideDialog()
    })
}


@Composable
fun CharacterDetailContent(
    state: CharacterDetailState,
    onIntent: (CharacterDetailIntent) -> Unit
) {
    LaunchedEffect(Unit) {
        onIntent.invoke(CharacterDetailIntent.GotoPassingArguments)
    }

    val character = state.characterDetail

    Scaffold(
        topBar = {
            ColoredCenteredTopBar(
                title = "My Details",
                onBack = {
                    onIntent.invoke(CharacterDetailIntent.OnBackPressed)
                }
            )
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                item {
                    Image(
                        painter = rememberAsyncImagePainter(model = character?.image),
                        contentDescription = character?.name,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(300.dp),
                        contentScale = ContentScale.Inside
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = character?.name.orEmpty(),
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    CharacterInfoItem(label = "ID", value = character?.id.toString())
                    CharacterInfoItem(label = "Species", value = character?.species.orEmpty())
                    /* CharacterInfoItem(label = "Max Ki", value = character?.maxKi.orEmpty())
                     CharacterInfoItem(label = "Race", value = character?.race.orEmpty())*/
                    CharacterInfoItem(label = "Gender", value = character?.gender.orEmpty())

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "Description",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )

                    /*Text(
                        text = character?.description.orEmpty(),
                        style = MaterialTheme.typography.bodyMedium,
                        textAlign = TextAlign.Justify,
                        modifier = Modifier.padding(top = 8.dp, bottom = 32.dp)
                    )*/
                }
            }
        }
    }





}