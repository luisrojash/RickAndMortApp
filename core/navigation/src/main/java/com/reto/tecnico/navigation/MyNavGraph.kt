package com.reto.tecnico.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.navigation
import com.reto.tecnico.character.presentation.navigation.CharacterNavigation
import com.reto.tecnico.character.presentation.navigation.characterScreen
import com.reto.tecnico.characterdetail.presentation.navigate.CharacterDetailNavigation
import com.reto.tecnico.characterdetail.presentation.navigate.characterDetailScreen

fun NavGraphBuilder.mainGraph(navController: NavController) {
    navigation(
        route = "/main",
        startDestination = CharacterNavigation.CHARACTER_ROUTE
    ) {
        characterScreen(
            navigateDetailCharacter = {
                navController.navigate(
                    CharacterDetailNavigation.getRouteToNavigate(it)
                )
            }
        )

        characterDetailScreen(
            onBackPressed = {
                navController.popBackStack()
            }
        )
    }
}