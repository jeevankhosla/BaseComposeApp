package com.autodemo.basecomposeapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.autodemo.basecomposeapp.ui.home.HomeRoute

@Composable
fun AppNavGraph(
    navController: NavHostController,
    startDestination: Destinations = Destinations.Home
) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable<Destinations.Home> {
            HomeRoute(
                onItemClick = { itemId ->
                    // Navigate to detail (not implemented yet, just log or toast)
                    println("Navigate into detail with id: $itemId")
                    // navController.navigate(Destinations.Detail(itemId))
                }
            )
        }
    }
}
