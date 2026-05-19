package com.example.nammakathey

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Map
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun BottomNavBar(navController: NavController, currentRoute: String) {
    NavigationBar(
        containerColor = Color.White,
        tonalElevation = 8.dp
    ) {
        // --- HOME / DISTRICT ITEM ---
        NavigationBarItem(
            selected = currentRoute == "HOME",
            onClick = {
                if (currentRoute != "HOME") {
                    navController.navigate("district") {
                        popUpTo("district") { inclusive = true }
                    }
                }
            },
            icon = { Icon(Icons.Default.Map, contentDescription = "HOME") },
            label = { Text("HOME") },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = PrimaryOrange,
                selectedTextColor = PrimaryOrange,
                indicatorColor = CardLightOrange
            )
        )

        // --- MAP ITEM ---
        NavigationBarItem(
            selected = currentRoute == "map",
            onClick = {
                if (currentRoute != "map") {
                    navController.navigate("map")
                }
            },
            icon = { Icon(Icons.Default.LocationOn, contentDescription = "MAP") },
            label = { Text("MAP") },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = PrimaryOrange,
                selectedTextColor = PrimaryOrange,
                indicatorColor = CardLightOrange
            )
        )

        // --- BADGES GALLERY ITEM ---
        NavigationBarItem(
            selected = currentRoute == "badges",
            onClick = {
                if (currentRoute != "badges") {
                    navController.navigate("badges_grid")
                }
            },
            icon = { Icon(Icons.Default.EmojiEvents, contentDescription = "Badges") },
            label = { Text("BADGES") },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = PrimaryOrange,
                selectedTextColor = PrimaryOrange,
                indicatorColor = CardLightOrange
            )
        )

        // --- PROFILE ITEM ---
        NavigationBarItem(
            selected = currentRoute == "profile",
            onClick = {
                if (currentRoute != "profile") {
                    navController.navigate("profile")
                }
            },
            icon = { Icon(Icons.Default.AccountCircle, contentDescription = "Profile") },
            label = { Text("PROFILE") },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = PrimaryOrange,
                selectedTextColor = PrimaryOrange,
                indicatorColor = CardLightOrange
            )
        )
    }
}
