package com.shilpakala.showcase

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.shilpakala.showcase.ui.screens.*
import com.shilpakala.showcase.ui.theme.ShilpaKalaShowcaseTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ShilpaKalaShowcaseTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "login") {
        composable("login") { LoginScreen(navController) }
        composable("signup") { SignUpScreen(navController) }
        composable("home") { HomeScreen(navController) }
        composable("gallery") { GalleryScreen(navController) }
        composable("detail/{sculptureId}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("sculptureId") ?: "0"
            DetailScreen(navController, id)
        }
        composable("heritage") { HeritageScreen(navController) }
        composable("wip") { WorkInProgressScreen(navController) }
        composable("artists") { ArtistsScreen(navController) }
        composable("artist_profile/{artistId}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("artistId") ?: "0"
            ArtistProfileScreen(navController, id)
        }
        composable("profile") { ProfileScreen(navController) }
        composable("favorites") { FavoritesScreen(navController) }
    }
}
