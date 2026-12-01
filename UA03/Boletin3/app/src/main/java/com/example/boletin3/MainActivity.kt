package com.example.boletin3

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.boletin3.data.TravelDiaryViewModel
import com.example.boletin3.ui.screens.AddDestinationScreen
import com.example.boletin3.ui.screens.DetailScreen
import com.example.boletin3.ui.screens.HomeScreen
import com.example.boletin3.ui.screens.SettingsScreen
import com.example.boletin3.ui.theme.Boletin3Theme

object Routes {
    const val HOME = "home"
    const val DETAIL = "detail/{destinationId}"
    const val ADD = "add"
    const val SETTINGS = "settings"

    fun detail(destinationId: Int): String = "detail/$destinationId"
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val viewModel = ViewModelProvider(this)[TravelDiaryViewModel::class.java]

        setContent {
            val isDarkMode = viewModel.isDarkMode

            SideEffect {
                enableEdgeToEdge(
                    statusBarStyle = if (isDarkMode) {
                        SystemBarStyle.dark(Color.TRANSPARENT)
                    } else {
                        SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
                    },
                    navigationBarStyle = if (isDarkMode) {
                        SystemBarStyle.dark(Color.TRANSPARENT)
                    } else {
                        SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
                    }
                )
            }

            Boletin3Theme(darkTheme = isDarkMode) {
                TravelDiaryNavHost(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun TravelDiaryNavHost(viewModel: TravelDiaryViewModel) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.HOME
    ) {
        composable(route = Routes.HOME) {
            HomeScreen(
                destinations = viewModel.destinations,
                onDestinationClick = { destinationId ->
                    navController.navigate(Routes.detail(destinationId))
                },
                onAddDestinationClick = {
                    navController.navigate(Routes.ADD)
                },
                onSettingsClick = {
                    navController.navigate(Routes.SETTINGS)
                }
            )
        }

        composable(
            route = Routes.DETAIL,
            arguments = listOf(
                navArgument("destinationId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            val destinationId = backStackEntry.arguments?.getInt("destinationId") ?: -1
            DetailScreen(
                destinationId = destinationId,
                getDestination = viewModel::getDestinationById,
                onBackClick = {
                    if (!navController.popBackStack(Routes.HOME, inclusive = false)) {
                        navController.navigate(Routes.HOME) {
                            popUpTo(Routes.HOME) { inclusive = true }
                        }
                    }
                }
            )
        }

        composable(route = Routes.ADD) {
            AddDestinationScreen(
                onSaveDestination = { name, country, description ->
                    viewModel.addDestination(
                        name = name,
                        country = country,
                        description = description
                    )
                    if (!navController.popBackStack(Routes.HOME, inclusive = false)) {
                        navController.navigate(Routes.HOME) {
                            popUpTo(Routes.HOME) { inclusive = true }
                        }
                    }
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(route = Routes.SETTINGS) {
            SettingsScreen(
                isDarkMode = viewModel.isDarkMode,
                notificationsEnabled = viewModel.notificationsEnabled,
                onDarkModeChange = viewModel::onDarkModeChange,
                onNotificationsChange = viewModel::onNotificationsChange,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}
