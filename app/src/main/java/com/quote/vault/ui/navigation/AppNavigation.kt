package com.quote.vault.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.quote.vault.ui.screens.CollectionDetailScreen
import com.quote.vault.ui.screens.CollectionsScreen
import com.quote.vault.ui.screens.FavoritesScreen
import com.quote.vault.ui.screens.HomeScreen
import com.quote.vault.ui.screens.SettingsScreen
import com.quote.vault.ui.screens.UserProfileScreen

object AppDestinations {
    const val HOME_ROUTE = "home"
    const val FAVORITES_ROUTE = "favorites"
    const val COLLECTIONS_ROUTE = "collections"
    const val COLLECTION_DETAIL_ROUTE = "collection_detail"
    const val SETTINGS_ROUTE = "settings"
    const val PROFILE_ROUTE = "profile"
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    
    NavHost(navController = navController, startDestination = AppDestinations.HOME_ROUTE) {
        composable(AppDestinations.HOME_ROUTE) {
            HomeScreen(
                onNavigateToFavorites = { navController.navigate(AppDestinations.FAVORITES_ROUTE) },
                onNavigateToCollections = { navController.navigate(AppDestinations.COLLECTIONS_ROUTE) },
                onNavigateToSettings = { navController.navigate(AppDestinations.SETTINGS_ROUTE) },
                onNavigateToProfile = { navController.navigate(AppDestinations.PROFILE_ROUTE) }
            )
        }
        
        composable(AppDestinations.FAVORITES_ROUTE) {
            FavoritesScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
        
        composable(AppDestinations.COLLECTIONS_ROUTE) {
            CollectionsScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToCollectionDetail = { collectionId ->
                    navController.navigate("${AppDestinations.COLLECTION_DETAIL_ROUTE}/$collectionId")
                }
            )
        }
        
        composable(
            route = "${AppDestinations.COLLECTION_DETAIL_ROUTE}/{collectionId}",
            arguments = listOf(navArgument("collectionId") { type = NavType.LongType })
        ) {
            CollectionDetailScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
        
        composable(AppDestinations.SETTINGS_ROUTE) {
            SettingsScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
        
        composable(AppDestinations.PROFILE_ROUTE) {
            UserProfileScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
