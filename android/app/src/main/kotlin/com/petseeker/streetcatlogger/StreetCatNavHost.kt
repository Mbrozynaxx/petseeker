package com.petseeker.streetcatlogger

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.*
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.*
import com.petseeker.streetcatlogger.ui.cats.*
import com.petseeker.streetcatlogger.ui.common.OfflineIndicator
import com.petseeker.streetcatlogger.ui.encounters.*
import com.petseeker.streetcatlogger.ui.map.MapScreen
import com.petseeker.streetcatlogger.ui.photos.*
import com.petseeker.streetcatlogger.ui.theme.StreetCatTheme

sealed class Screen(val route: String, val label: String, val icon: ImageVector) {
    object Cats : Screen("cats", "Cats", Icons.Default.List)
    object Map : Screen("map", "Map", Icons.Default.LocationOn)
}

@Composable
fun StreetCatNavHost() {
    val navController = rememberNavController()
    val backstackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backstackEntry?.destination?.route
    val topLevelRoutes = listOf(Screen.Cats.route, Screen.Map.route)
    val showBottomBar = topLevelRoutes.any { currentRoute == it }

    StreetCatTheme {
        Scaffold(
            topBar = {
                OfflineIndicator()
            },
            bottomBar = {
                if (showBottomBar) {
                    NavigationBar {
                        listOf(Screen.Cats, Screen.Map).forEach { screen ->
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
                                icon = { Icon(screen.icon, screen.label) },
                                label = { Text(screen.label) }
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = Screen.Cats.route,
                modifier = Modifier.padding(innerPadding)
            ) {
                // Cat list
                composable(Screen.Cats.route) {
                    CatListScreen(
                        onCatClick = { catId -> navController.navigate("cats/$catId") },
                        onAddCat = { navController.navigate("cats/new") }
                    )
                }
                // Cat detail
                composable(
                    "cats/{catId}",
                    arguments = listOf(navArgument("catId") { type = NavType.StringType })
                ) { backStack ->
                    val catId = backStack.arguments?.getString("catId") ?: return@composable
                    CatDetailScreen(
                        catId = catId,
                        onNavigateBack = { navController.popBackStack() },
                        onEditCat = { navController.navigate("cats/$it/edit") },
                        onAddEncounter = { navController.navigate("encounters/new?catId=$it") },
                        onEncounterClick = { navController.navigate("encounters/$it") }
                    )
                }
                // New cat
                composable("cats/new") {
                    CatFormScreen(
                        catId = null,
                        onNavigateBack = { navController.popBackStack() }
                    )
                }
                // Edit cat
                composable(
                    "cats/{catId}/edit",
                    arguments = listOf(navArgument("catId") { type = NavType.StringType })
                ) { backStack ->
                    val catId = backStack.arguments?.getString("catId") ?: return@composable
                    CatFormScreen(
                        catId = catId,
                        onNavigateBack = { navController.popBackStack() }
                    )
                }
                // New encounter
                composable(
                    "encounters/new?catId={catId}",
                    arguments = listOf(navArgument("catId") { type = NavType.StringType })
                ) { backStack ->
                    val catId = backStack.arguments?.getString("catId") ?: return@composable
                    EncounterFormScreen(
                        catId = catId,
                        onNavigateBack = { navController.popBackStack() }
                    )
                }
                // Encounter detail
                composable(
                    "encounters/{encounterId}",
                    arguments = listOf(navArgument("encounterId") { type = NavType.StringType })
                ) { backStack ->
                    val encounterId = backStack.arguments?.getString("encounterId") ?: return@composable
                    EncounterDetailScreen(
                        encounterId = encounterId,
                        onNavigateBack = { navController.popBackStack() }
                    )
                }
                // Photo gallery
                composable(
                    "photos?encounterId={encounterId}",
                    arguments = listOf(navArgument("encounterId") { type = NavType.StringType })
                ) { backStack ->
                    val encounterId = backStack.arguments?.getString("encounterId") ?: return@composable
                    PhotoGalleryScreen(
                        encounterId = encounterId,
                        onNavigateBack = { navController.popBackStack() },
                        onPhotoClick = { navController.navigate("photos/$it") }
                    )
                }
                // Photo viewer
                composable(
                    "photos/{photoId}",
                    arguments = listOf(navArgument("photoId") { type = NavType.StringType })
                ) { backStack ->
                    val photoId = backStack.arguments?.getString("photoId") ?: return@composable
                    PhotoViewerScreen(
                        photoId = photoId,
                        onNavigateBack = { navController.popBackStack() }
                    )
                }
                // Map
                composable(Screen.Map.route) {
                    MapScreen(
                        catId = "",
                        onNavigateBack = { navController.popBackStack() },
                        onEncounterClick = { navController.navigate("encounters/$it") }
                    )
                }
            }
        }
    }
}
