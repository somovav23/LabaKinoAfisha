package com.example.labakinoafisha.ui.screens

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.labakinoafisha.R
import com.example.labakinoafisha.data.models.DataManager
import com.example.labakinoafisha.data.models.Session
import com.example.labakinoafisha.ui.adapters.SessionAdapter

class FilmDetailActivity : AppCompatActivity() {

    private var sessionsList = mutableListOf<Session>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_film_detail)

        val filmId = intent.getIntExtra("film_id", -1)
        if (filmId != -1) {
            displayFilmDetails(filmId)
        }
    }

    private fun displayFilmDetails(filmId: Int) {
        val film = DataManager.loadFilms(this).find { it.id == filmId }
        film?.let {
            findViewById<TextView>(R.id.detailTitle).text = it.title
            findViewById<TextView>(R.id.detailDescription).text = it.description
            findViewById<TextView>(R.id.detailGenre).text = it.genre
            findViewById<TextView>(R.id.detailDuration).text = "${it.duration} " + getString(R.string.film_duration)
            findViewById<TextView>(R.id.detailRating).text = getString(R.string.film_rating) + ": ${it.rating}"

            val resourceId = resources.getIdentifier(
                it.poster, "drawable", packageName
            )
            if (resourceId != 0) {
                findViewById<ImageView>(R.id.detailPoster).setImageResource(resourceId)
            }

            setupSessions(it.id)
        }
    }

    private fun setupSessions(filmId: Int) {
        sessionsList = DataManager.loadSessions(this).filter { it.filmId == filmId }.toMutableList()
        val adapter = SessionAdapter { session ->
            val intent = Intent(this, TicketPurchaseActivity::class.java)
            intent.putExtra("session_id", session.id)
            startActivityForResult(intent, 100)
        }

        findViewById<RecyclerView>(R.id.sessionsRecyclerView).apply {
            this.adapter = adapter
            layoutManager = LinearLayoutManager(this@FilmDetailActivity)
        }

        adapter.submitList(sessionsList)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == 100 && resultCode == RESULT_OK) {
            val sessionId = data?.getIntExtra("updated_session_id", -1) ?: -1
            val updatedSeats = data?.getIntExtra("updated_seats", -1) ?: -1

            if (sessionId != -1 && updatedSeats != -1) {
                val index = sessionsList.indexOfFirst { it.id == sessionId }
                if (index != -1) {
                    sessionsList[index] = sessionsList[index].copy(availableSeats = updatedSeats)
                    findViewById<RecyclerView>(R.id.sessionsRecyclerView).adapter?.notifyItemChanged(index)
                }
            }
        }
    }
}