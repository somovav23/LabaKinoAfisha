package com.example.labakinoafisha.data.models

data class Session(
    val id: Int,
    val filmId: Int,
    val date: String,
    val time: String,
    val price: Double,
    val availableSeats: Int
)