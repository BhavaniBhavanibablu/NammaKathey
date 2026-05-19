package com.example.nammakathey

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun QuizScreen(navController: NavController, heroName: String) {
    val context = LocalContext.current
    val hero = loadHeroes(context).find { it.name == heroName } ?: return

    var qIndex by remember { mutableIntStateOf(0) }
    var isEnglish by remember { mutableStateOf(true) }
    val currentQ = hero.quizzes[qIndex]

    Column(modifier = Modifier.fillMaxSize().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Question ${qIndex + 1}/${hero.quizzes.size}", fontWeight = FontWeight.Bold)
            Button(onClick = { isEnglish = !isEnglish }) { Text(if (isEnglish) "ಕನ್ನಡ" else "EN") }
        }

        Spacer(modifier = Modifier.height(40.dp))

        Text(
            text = if (isEnglish) currentQ.question_en else currentQ.question_kn,
            fontSize = 20.sp, fontWeight = FontWeight.Medium
        )

        Spacer(modifier = Modifier.height(30.dp))

        val options = if (isEnglish) currentQ.options_en else currentQ.options_kn
        options.forEachIndexed { index, text ->
            Button(
                onClick = {
                    if (index == currentQ.correctIndex) {
                        if (qIndex < hero.quizzes.size - 1) qIndex++
                        else {
                            BadgeTracker.earnBadge(context, hero.name)
                            navController.navigate("badge/${hero.name}")
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
            ) { Text(text) }
        }
    }
}