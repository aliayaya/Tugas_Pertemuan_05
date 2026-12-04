package com.example.katalogmatakuliah.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.katalogmatakuliah.ui.screens.DetailScreen
import com.example.katalogmatakuliah.ui.screens.HomeScreen
import com.example.katalogmatakuliah.ui.screens.SettingsScreen
import com.example.katalogmatakuliah.ui.viewmodel.DetailViewModel
import com.example.katalogmatakuliah.ui.viewmodel.HomeViewModel
import com.example.katalogmatakuliah.ui.viewmodel.SettingsViewModel
import kotlinx.serialization.Serializable

@Serializable
object HomeRoute

@Serializable
data class DetailRoute(val postId: Int)

@Serializable
object SettingsRoute

@Composable
fun AppNavHost(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = HomeRoute
    ) {
        composable<HomeRoute> {
            val viewModel: HomeViewModel = viewModel()
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()

            HomeScreen(
                uiState = uiState,
                onSearchQueryChange = viewModel::onSearchQueryChanged,
                onPostClick = { postId ->
                    navController.navigate(DetailRoute(postId))
                },
                onSettingsClick = {
                    navController.navigate(SettingsRoute)
                },
                onRetry = viewModel::loadPosts
            )
        }

        composable<DetailRoute> { backStackEntry ->
            val route: DetailRoute = backStackEntry.toRoute()
            val viewModel: DetailViewModel = viewModel()
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()

            LifecycleEventEffect(Lifecycle.Event.ON_RESUME) {
                viewModel.loadPost(route.postId)
            }

            DetailScreen(
                uiState = uiState,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable<SettingsRoute> {
            val viewModel: SettingsViewModel = viewModel()
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()

            SettingsScreen(
                uiState = uiState,
                onDarkModeChange = viewModel::setDarkMode,
                onSortOrderChange = viewModel::setSortOrder,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}
