package com.example.labakinoafisha.data.models

data class Film(
    val id: Int,
    val title: String,
    val description: String,
    val genre: String,
    val duration: Int,
    val poster: String,
    val rating: Double
)