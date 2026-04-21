package com.petseeker.streetcatlogger

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.petseeker.streetcatlogger.ui.theme.StreetCatTheme

sealed class Screen(val route: String, val label: String, val icon: ImageVector) {
    object Cats : Screen("cats", "Cats", Icons.Default.List)
    object Map : Screen("map", "Map", Icons.Default.LocationOn)
}

@Composable
fun StreetCatNavHost() {
    val navController = rememberNavController()
    val screens = listOf(Screen.Cats, Screen.Map)
    val backstackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backstackEntry?.destination?.route

    StreetCatTheme {
        Scaffold(
            bottomBar = {
                NavigationBar {
                    screens.forEach { screen ->
                        NavigationBarItem(
                            selected = currentRoute == screen.route,
                            onClick = {
                                navController.navigate(screen.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = { Icon(screen.icon, contentDescription = screen.label) },
                            label = { Text(screen.label) }
                        )
                    }
                }
            }
        ) { _ ->
            NavHost(navController = navController, startDestination = Screen.Cats.route) {
                composable(Screen.Cats.route) { /* CatListScreen placeholder */ }
                composable(
                    "cats/{catId}",
                    arguments = listOf(navArgument("catId") { type = NavType.StringType })
                ) { /* CatDetailScreen placeholder */ }
                composable(Screen.Map.route) { /* MapScreen placeholder */ }
            }
        }
    }
}
