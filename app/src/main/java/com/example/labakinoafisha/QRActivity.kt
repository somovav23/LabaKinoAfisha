package com.example.labakinoafisha

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView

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
        findViewById<TextView>(R.id.qrTicketCount).text = "Билетов: $ticketCount"
        findViewById<TextView>(R.id.qrTotalPrice).text = "Сумма: ${totalPrice} руб"
    }

    fun onCloseQR(view: android.view.View) {
        finish()
    }
}