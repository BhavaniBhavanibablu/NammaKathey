package com.example.nammakathey

import android.content.Context
import org.json.JSONArray

fun loadHeroes(context: Context): List<Hero> {
    return try {
        val jsonString = context.assets.open("heroes.json").bufferedReader().use { it.readText() }
        val jsonArray = JSONArray(jsonString)
        val heroList = mutableListOf<Hero>()

        for (i in 0 until jsonArray.length()) {
            val obj = jsonArray.getJSONObject(i)

            // Parse Story Pages
            val sEn = obj.getJSONArray("story_en")
            val storyEn = List(sEn.length()) { sEn.getString(it) }
            val sKn = obj.getJSONArray("story_kn")
            val storyKn = List(sKn.length()) { sKn.getString(it) }

            // Parse Quiz List
            val qArray = obj.getJSONArray("quizzes")
            val quizList = mutableListOf<QuizQuestion>()
            for (j in 0 until qArray.length()) {
                val qObj = qArray.getJSONObject(j)
                val optEn = qObj.getJSONArray("options_en")
                val optKn = qObj.getJSONArray("options_kn")

                quizList.add(QuizQuestion(
                    question_en = qObj.getString("question_en"),
                    question_kn = qObj.getString("question_kn"),
                    options_en = List(optEn.length()) { optEn.getString(it) },
                    options_kn = List(optKn.length()) { optKn.getString(it) },
                    correctIndex = qObj.getInt("correctIndex")
                ))
            }

            heroList.add(Hero(
                name = obj.getString("name"),
                district = obj.getString("district"),
                story_en = storyEn,
                story_kn = storyKn,
                quizzes = quizList
            ))
        }
        heroList
    } catch (e: Exception) { emptyList() }
}