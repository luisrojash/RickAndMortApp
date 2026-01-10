package com.reto.tecnico.characterdetail.presentation.navigate

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.reto.tecnico.characterdetail.presentation.CharacterDetailScreen


object CharacterDetailNavigation {

    const val arg_start_id_user = "arg_start_id_user"
    const val CHARACTER_DETAIL_ROUTE = "/character_detail_router/{$arg_start_id_user}"
    fun getRouteToNavigate(idUser: String): String {
        return CHARACTER_DETAIL_ROUTE.replace("{$arg_start_id_user}", idUser)
    }
}


fun NavGraphBuilder.characterDetailScreen(
    onBackPressed: () -> Unit
) {
    composable(

        CharacterDetailNavigation.CHARACTER_DETAIL_ROUTE,
        arguments = listOf(
            navArgument(CharacterDetailNavigation.arg_start_id_user) {
                type = NavType.StringType
                defaultValue = ""
            }

        )
    ) {
        CharacterDetailScreen(
            onBackPressed = onBackPressed
        )
    }
}