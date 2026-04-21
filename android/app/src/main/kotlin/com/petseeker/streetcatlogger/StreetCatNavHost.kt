package com.petseeker.streetcatlogger

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.petseeker.streetcatlogger.ui.theme.StreetCatTheme

@Composable
fun StreetCatNavHost() {
    val navController = rememberNavController()
    StreetCatTheme {
        NavHost(navController = navController, startDestination = "cats") {
            composable("cats") { /* CatListScreen — wired in later */ }
        }
    }
}
