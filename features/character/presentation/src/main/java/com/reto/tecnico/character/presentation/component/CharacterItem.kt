package com.reto.tecnico.character.presentation.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.reto.tecnico.character.domain.entities.CharacterUi

@Composable
fun CharacterItem(character: CharacterUi, onClickItem: (CharacterUi) -> Unit) {
    Card(
        modifier = Modifier
            .clickable {
                onClickItem(character)
            }
            .fillMaxWidth(),
        elevation = CardDefaults.cardElevation(8.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = rememberAsyncImagePainter(model = character.image),
                contentDescription = character.name,
                modifier = Modifier
                    .size(80.dp)
                    .padding(end = 16.dp),
                contentScale = ContentScale.FillBounds
            )

            Column {
                Text(
                    text = character.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(text = "species: ${character.species}")
                Text(text = "Gender: ${character.gender}")
            }
        }
    }
}

@Composable
@Preview
fun CharacterScreenPreview() {
    CharacterItem(
        character =
            CharacterUi(
                id = "1",
                image = "",
                name = "Ejemplo 1",
                species = "zasd",
                gender = "saasdad"
            ),
        onClickItem = {

        }
    )
}