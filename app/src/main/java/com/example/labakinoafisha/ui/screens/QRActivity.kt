package com.example.labakinoafisha.ui.screens

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.labakinoafisha.R

class QRActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_qr)

        val filmTitle = intent.getStringExtra("film_title") ?: ""
        val sessionTime = intent.getStringExtra("session_time") ?: ""
        val ticketCount = intent.getIntExtra("ticket_count", 1)
        val totalPrice = intent.getDoubleExtra("total_price", 0.0)

        findViewById<TextView>(R.id.qrFilmTitle).text = filmTitle
        findViewById<TextView>(R.id.qrSessionTime).text = sessionTime
        findViewById<TextView>(R.id.qrTicketCount).text = getString(R.string.tickets_count) + ": $ticketCount"
        findViewById<TextView>(R.id.qrTotalPrice).text = getString(R.string.amount) + ": ${totalPrice} " + getString(R.string.currency_rub)

        val qrCodeImage = findViewById<ImageView>(R.id.qrCodeImage)
        qrCodeImage.setImageResource(R.drawable.qr_ticket)
    }

    fun onCloseQR(view: View) {
        finish()
    }
}