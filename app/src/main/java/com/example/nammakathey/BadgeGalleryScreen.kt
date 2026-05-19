package com.example.nammakathey

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun BadgeGalleryScreen(navController: NavController) {
    val context = LocalContext.current
    val earned = BadgeTracker.getEarnedBadges(context)
    val allHeroes = loadHeroes(context)

    Scaffold(bottomBar = { BottomNavBar(navController, "badges") }) { padding ->
        Column(modifier = Modifier.fillMaxSize().background(BackgroundCream).padding(padding)) {
            // Gradient Header
            Box(Modifier.fillMaxWidth().height(200.dp).background(
                Brush.horizontalGradient(listOf(Color(0xFFFFB300), Color(0xFFFF6F00))),
                shape = RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp)
            ), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Heritage Badges", color = Color.White, fontSize = 32.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(8.dp))
                    Surface(color = Color.White.copy(0.2f), shape = RoundedCornerShape(20.dp)) {
                        Text("${earned.size} Collected", color = Color.White, modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp), fontWeight = FontWeight.Bold)
                    }
                }
            }

            LazyVerticalGrid(columns = GridCells.Fixed(2), modifier = Modifier.padding(16.dp), horizontalArrangement = Arrangement.spacedBy(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                items(allHeroes) { hero ->
                    val isUnlocked = earned.contains(hero.name)
                    Card(
                        modifier = Modifier.height(180.dp),
                        shape = RoundedCornerShape(28.dp),
                        colors = CardDefaults.cardColors(containerColor = if (isUnlocked) Color.White else Color(0xFFE0E0E0).copy(0.5f)),
                        border = if (isUnlocked) BorderStroke(2.dp, UnlockedGold) else null
                    ) {
                        Column(Modifier.fillMaxSize().padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                            Icon(
                                if (isUnlocked) Icons.Default.EmojiEvents else Icons.Default.Lock,
                                contentDescription = null,
                                modifier = Modifier.size(48.dp),
                                tint = if (isUnlocked) UnlockedGold else Color.Gray
                            )
                            Spacer(Modifier.height(12.dp))
                            Text(hero.name, textAlign = TextAlign.Center, fontWeight = FontWeight.ExtraBold, fontSize = 14.sp, color = if (isUnlocked) Color.Black else Color.Gray)
                            if (!isUnlocked) Text("UNLOCK NOW", fontSize = 10.sp, color = Color.Gray, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}