package com.example.nammakathey

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun HeroListScreen(navController: NavController, district: String) {
    val context = LocalContext.current
    val heroes = loadHeroes(context).filter { it.district.equals(district, ignoreCase = true) }

    Column(modifier = Modifier.fillMaxSize()) {
        Text("$district Heroes", fontSize = 22.sp, modifier = Modifier.padding(16.dp), style = MaterialTheme.typography.headlineMedium)
        LazyColumn {
            items(heroes) { hero ->
                Card(modifier = Modifier.fillMaxWidth().padding(8.dp).clickable { navController.navigate("story/${hero.name}") }) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(hero.name, style = MaterialTheme.typography.titleLarge)
                        Text("District: ${hero.district}", style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}