package com.example.nammakathey

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun BadgeScreen(navController: NavController, heroName: String) {
    val gradient = Brush.verticalGradient(listOf(Color(0xFFFFD700), Color(0xFFFFA500)))
    Box(modifier = Modifier.fillMaxSize().background(gradient)) {
        Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
            Text("🎉 Congratulations!", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color.White)
            Text("You earned a Heritage Badge for", color = Color.White)
            Text(heroName, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color.White)
            Button(onClick = { navController.navigate("district") }, modifier = Modifier.padding(top = 30.dp), colors = ButtonDefaults.buttonColors(containerColor = Color.White)) {
                Text("Back to Home", color = Color.Black)
            }
        }
    }
}