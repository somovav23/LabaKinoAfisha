package com.example.labakinoafisha.data.models

data class Booking(
    val sessionId: Int,
    val ticketCount: Int,
    val totalPrice: Double,
    val purchaseDate: String,
    val status: String
)