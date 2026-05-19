package com.example.nammakathey

import android.content.Context

object BadgeTracker {
    fun earnBadge(context: Context, heroName: String) {
        val prefs = context.getSharedPreferences("badges_prefs", Context.MODE_PRIVATE)
        prefs.edit().putBoolean(heroName, true).apply()
    }

    fun getEarnedBadges(context: Context): List<String> {
        val prefs = context.getSharedPreferences("badges_prefs", Context.MODE_PRIVATE)
        return prefs.all.filter { it.value == true }.keys.toList()
    }
}