package com.example.labakinoafisha

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*

class TicketPurchaseActivity : AppCompatActivity() {

    private var ticketCount = 1
    private lateinit var session: Session
    private lateinit var film: Film

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ticket_purchase)

        val sessionId = intent.getIntExtra("session_id", -1)
        if (sessionId != -1) {
            setupPurchase(sessionId)
        }
    }

    private fun setupPurchase(sessionId: Int) {
        val sessions = DataManager.loadSessions(this)
        session = sessions.find { it.id == sessionId }!!
        film = DataManager.loadFilms(this).find { it.id == session.filmId }!!

        findViewById<TextView>(R.id.purchaseFilmTitle).text = film.title
        findViewById<TextView>(R.id.purchaseSessionTime).text = "${session.date} ${session.time}"
        findViewById<TextView>(R.id.purchasePrice).text = "Цена за билет: ${session.price} руб"

        updateTotalPrice()
        updateAvailableSeats()

        val minusButton = findViewById<Button>(R.id.btnMinus)
        val plusButton = findViewById<Button>(R.id.btnPlus)
        val ticketCountText = findViewById<TextView>(R.id.ticketCount)

        minusButton.setOnClickListener {
            if (ticketCount > 1) {
                ticketCount--
                ticketCountText.text = ticketCount.toString()
                updateTotalPrice()
            }
        }

        plusButton.setOnClickListener {
            if (ticketCount < session.availableSeats) {
                ticketCount++
                ticketCountText.text = ticketCount.toString()
                updateTotalPrice()
            }
        }
    }

    private fun updateTotalPrice() {
        val totalPrice = session.price * ticketCount
        findViewById<TextView>(R.id.totalPrice).text = "Общая стоимость: ${totalPrice} руб"
        updateAvailableSeats()
    }

    private fun updateAvailableSeats() {
        val remainingSeats = session.availableSeats - ticketCount
        findViewById<TextView>(R.id.availableSeats).text = "Осталось мест: $remainingSeats"
    }

    fun onConfirmPurchase(view: android.view.View) {
        val updatedSession = session.copy(availableSeats = session.availableSeats - ticketCount)

        val intent = Intent(this, QRActivity::class.java)
        intent.putExtra("film_title", film.title)
        intent.putExtra("session_time", "${session.date} ${session.time}")
        intent.putExtra("ticket_count", ticketCount)
        intent.putExtra("total_price", session.price * ticketCount)

        setResult(RESULT_OK, Intent().apply {
            putExtra("updated_session_id", session.id)
            putExtra("updated_seats", updatedSession.availableSeats)
        })

        startActivity(intent)
        finish()
    }

    fun onCancelPurchase(view: android.view.View) {
        finish()
    }
}