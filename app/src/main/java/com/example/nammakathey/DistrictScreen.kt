package com.example.nammakathey

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun DistrictScreen(navController: NavController) {
    val districts = listOf(
        "Belagavi" to Color(0xFFFF7043),
        "Mysuru" to Color(0xFF26C6DA),
        "Chitradurga" to Color(0xFFFFEE58),
        "Bijapur" to Color(0xFFFFA726),
        "Bangalore" to Color(0xFF66BB6A)
    )

    Scaffold(
        // This calls the shared BottomNavBar we created in the other file
        bottomBar = { BottomNavBar(navController, "HOME") }
    ) { padding ->
        Column(modifier = Modifier
            .fillMaxSize()
            .background(BackgroundCream) // Ensure this is defined in Hero.kt
            .padding(padding)
            .padding(16.dp)) {

            // Instruction Card (Image 2 Style)
            Card(
                modifier = Modifier.fillMaxWidth().padding(bottom = 20.dp),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = CardLightOrange),
                border = BorderStroke(1.dp, PrimaryOrange.copy(0.3f))
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.MenuBook, null, tint = PrimaryOrange)
                        Spacer(Modifier.width(10.dp))
                        Text("How to use Namma-Kathey:", fontWeight = FontWeight.ExtraBold, fontSize = 18.sp)
                    }
                    val steps = listOf(
                        "Select a district below.",
                        "Choose a Hero and swipe to read the story.",
                        "Tap the language button to switch English / Kannada",
                        "Complete the quiz and earn Badges!"
                    )
                    steps.forEachIndexed { i, s ->
                        Row(Modifier.padding(top = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                            Surface(Modifier.size(24.dp), shape = CircleShape, color = PrimaryOrange) {
                                Text("${i+1}", color = Color.White, fontSize = 12.sp, textAlign = TextAlign.Center, modifier = Modifier.padding(top = 2.dp))
                            }
                            Spacer(Modifier.width(12.dp))
                            Text(s, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                        }
                    }
                }
            }

            // District Grid
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(districts) { (name, color) ->
                    Card(
                        onClick = { navController.navigate("heroList/$name") },
                        modifier = Modifier.height(90.dp),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(3.dp)
                    ) {
                        Row(Modifier.fillMaxSize().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                            Surface(Modifier.size(14.dp), shape = CircleShape, color = color) {}
                            Spacer(Modifier.width(12.dp))
                            Text(name, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        }
                    }
                }
            } // Close Grid
        } // Close Column
    } // Close Scaffold
} // Close Function