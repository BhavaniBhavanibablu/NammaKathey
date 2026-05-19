package com.example.nammakathey

import androidx.compose.ui.graphics.Color

// UI Theme Colors
val PrimaryOrange = Color(0xFFFF9800)
val BackgroundCream = Color(0xFFFFF8F1)
val CardLightOrange = Color(0xFFFFF3E0)
val UnlockedGold = Color(0xFFFFD700)

data class QuizQuestion(
    val question_en: String,
    val question_kn: String,
    val options_en: List<String>,
    val options_kn: List<String>,
    val correctIndex: Int
)

data class Hero(
    val name: String,
    val district: String,
    val story_en: List<String>,
    val story_kn: List<String>,
    val quizzes: List<QuizQuestion>
)