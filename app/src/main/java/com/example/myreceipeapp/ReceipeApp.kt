package com.example.myreceipeapp

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

@Composable
fun ReceipeApp(navController: NavHostController) {

    val viewModel: MainViewModel = viewModel()
    val viewState by viewModel.categoryState

    NavHost(navController = navController, startDestination = Screen.ReceipeScreen.route) {

        composable(Screen.ReceipeScreen.route) {
            ReceipeScreen(
                viewState = viewState,
                navigateToDetail = { category ->
                    navController.currentBackStackEntry
                        ?.savedStateHandle
                        ?.set("cat", category)

                    navController.navigate(Screen.DetailScreen.route)
                }
            )
        }

        composable(Screen.DetailScreen.route) {
            val category = navController.previousBackStackEntry
                ?.savedStateHandle
                ?.get<Category>("cat")
                ?: Category("", "", "", "")

            CategoryDetailScreen(category)
        }
    }
}
