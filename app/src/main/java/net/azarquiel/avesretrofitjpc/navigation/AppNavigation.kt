package net.azarquiel.avesretrofitjpc.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import net.azarquiel.avesretrofitjpc.screens.MainScreen
import net.azarquiel.avesretrofitjpc.screens.RecursoDetailScreen
import net.azarquiel.avesretrofitjpc.screens.RecursosScreen
import net.azarquiel.avesretrofitjpc.screens.ZonaDetailScreen
import net.azarquiel.avesretrofitjpc.viewmodel.MainViewModel

@Composable
fun AppNavigation(viewModel: MainViewModel) {
    val navController = rememberNavController()
    NavHost(navController = navController,
        startDestination = AppScreens.MainScreen.route){
        composable(AppScreens.MainScreen.route){
            MainScreen(navController, viewModel)
        }
        composable(AppScreens.ZonaDetailScreen.route){
            ZonaDetailScreen(navController, viewModel)
        }
        composable(AppScreens.RecursosScreen.route) {
            RecursosScreen(navController, viewModel)
        }
        composable(AppScreens.RecursoDetailScreen.route) {
            RecursoDetailScreen(navController, viewModel)
        }
    }
}
sealed class AppScreens(val route: String) {
    object MainScreen: AppScreens(route = "MainScreen")
    object ZonaDetailScreen: AppScreens(route = "ZonaDetailScreen")
    object RecursosScreen: AppScreens(route = "RecursosScreen")
    object RecursoDetailScreen: AppScreens(route = "RecursoDetailScreen")

}