package com.reto.tecnico.character.presentation.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.reto.tecnico.character.presentation.CharacterScreen


object CharacterNavigation {
    const val CHARACTER_ROUTE = "/character_router"

    sealed class CharacterRoutes(val route: String) {
        data object Character : CharacterRoutes(CHARACTER_ROUTE)
    }
}


fun NavGraphBuilder.characterScreen(
    navigateDetailCharacter: (String) -> Unit
) {
    composable(
        route = CharacterNavigation.CharacterRoutes.Character.route
    ) {
        CharacterScreen(
            navigateDetailCharacter = navigateDetailCharacter
        )
    }
}