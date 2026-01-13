package com.mensajespositivos.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.mensajespositivos.app.ui.MessageViewModel
import com.mensajespositivos.app.ui.screens.CategoriesScreen
import com.mensajespositivos.app.ui.screens.FavoritesScreen
import com.mensajespositivos.app.ui.screens.HomeScreen

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Favorites : Screen("favorites")
    object Categories : Screen("categories")
}

@Composable
fun AppNavigation(
    navController: NavHostController,
    viewModel: MessageViewModel,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        modifier = modifier
    ) {
        composable(Screen.Home.route) {
            HomeScreen(viewModel = viewModel)
        }
        composable(Screen.Favorites.route) {
            FavoritesScreen(viewModel = viewModel)
        }
        composable(Screen.Categories.route) {
            CategoriesScreen(viewModel = viewModel)
        }
    }
}
