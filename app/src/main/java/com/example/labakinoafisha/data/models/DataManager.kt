package com.example.labakinoafisha.data.models

import android.content.Context
import com.example.labakinoafisha.R
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object DataManager {
    fun loadFilms(context: Context): List<Film> {
        return try {
            val inputStream = context.resources.openRawResource(R.raw.films)
            val jsonString = inputStream.bufferedReader().use { it.readText() }
            val type = object : TypeToken<List<Film>>() {}.type
            Gson().fromJson(jsonString, type)
        } catch (e: Exception) {
            emptyList()
        }
    }

    fun loadSessions(context: Context): List<Session> {
        return try {
            val inputStream = context.resources.openRawResource(R.raw.sessions)
            val jsonString = inputStream.bufferedReader().use { it.readText() }
            val type = object : TypeToken<List<Session>>() {}.type
            Gson().fromJson(jsonString, type)
        } catch (e: Exception) {
            emptyList()
        }
    }

    fun loadCinemaInfo(context: Context): Cinema {
        return try {
            val inputStream = context.resources.openRawResource(R.raw.cinema)
            val jsonString = inputStream.bufferedReader().use { it.readText() }
            Gson().fromJson(jsonString, Cinema::class.java)
        } catch (e: Exception) {
            Cinema(
                "Кинотеатр N",
                "ул. Кинотеатральная, 1",
                "+7 (999) 123-45-67",
                "10:00 - 23:00",
                "Современный кинотеатр"
            )
        }
    }
}