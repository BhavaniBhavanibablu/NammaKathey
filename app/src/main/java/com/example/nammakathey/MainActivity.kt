package com.example.nammakathey

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.nammakathey.ui.theme.NammaKatheyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            NammaKatheyTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()

                    NavHost(
                        navController = navController,
                        startDestination = "front_page"
                    ) {
                        // --- FRONT PAGE ---
                        composable("front_page") {
                            FrontPageScreen(navController)
                        }

                        // --- AUTHENTICATION SCREEN ---
                        composable("login") {
                            AuthScreen(onLoginClick = {
                                navController.navigate("district") {
                                    popUpTo("login") { inclusive = true }
                                }
                            })
                        }

                        // --- MAIN DISTRICT SCREEN ---
                        composable("district") {
                            DistrictScreen(navController)
                        }

                        // --- BADGE GALLERY ---
                        composable("badges_grid") {
                            BadgeGalleryScreen(navController)
                        }

                        // --- USER PROFILE SCREEN ---
                        composable("profile") {
                            ProfileScreen(navController)
                        }

                        // --- MAP SCREEN ---
                        composable("map") {
                            MapScreen(navController)
                        }

                        // --- HERO LIST SCREEN ---
                        composable(
                            route = "heroList/{district}",
                            arguments = listOf(navArgument("district") { type = NavType.StringType })
                        ) { backStackEntry ->
                            val district = backStackEntry.arguments?.getString("district") ?: ""
                            HeroListScreen(navController, district)
                        }

                        // --- STORY SCREEN ---
                        composable(
                            route = "story/{heroName}",
                            arguments = listOf(navArgument("heroName") { type = NavType.StringType })
                        ) { backStackEntry ->
                            val heroName = backStackEntry.arguments?.getString("heroName") ?: ""
                            StoryScreen(navController, heroName)
                        }

                        // --- QUIZ SCREEN ---
                        composable(
                            route = "quiz/{heroName}",
                            arguments = listOf(navArgument("heroName") { type = NavType.StringType })
                        ) { backStackEntry ->
                            val heroName = backStackEntry.arguments?.getString("heroName") ?: ""
                            QuizScreen(navController, heroName)
                        }

                        // --- CELEBRATION SCREEN ---
                        composable(
                            route = "badge/{heroName}",
                            arguments = listOf(navArgument("heroName") { type = NavType.StringType })
                        ) { backStackEntry ->
                            val heroName = backStackEntry.arguments?.getString("heroName") ?: ""
                            FinalBadgeCelebrateScreen(navController, heroName)
                        }
                    }
                }
            }
        }
    }
}
