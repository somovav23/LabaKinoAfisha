package com.example.labakinoafisha

data class Film(
    val id: Int,
    val title: String,
    val description: String,
    val genre: String,
    val duration: Int,
    val poster: String,
    val rating: Double
)

data class Session(
    val id: Int,
    val filmId: Int,
    val date: String,
    val time: String,
    val price: Double,
    val availableSeats: Int
)

data class Cinema(
    val name: String,
    val address: String,
    val phone: String,
    val workingHours: String,
    val description: String
)

data class Booking(
    val sessionId: Int,
    val ticketCount: Int,
    val totalPrice: Double,
    val purchaseDate: String,
    val status: String
)