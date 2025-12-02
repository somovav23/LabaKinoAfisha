package com.example.labakinoafisha

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    private lateinit var filmsRecyclerView: RecyclerView
    private lateinit var filmAdapter: FilmAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        setupRecyclerView()
        loadFilms()
    }

    private fun setupRecyclerView() {
        filmsRecyclerView = findViewById(R.id.filmsRecyclerView)
        filmAdapter = FilmAdapter { film ->
            val intent = Intent(this, FilmDetailActivity::class.java)
            intent.putExtra("film_id", film.id)
            startActivity(intent)
        }
        filmsRecyclerView.adapter = filmAdapter
        filmsRecyclerView.layoutManager = LinearLayoutManager(this)
    }

    private fun loadFilms() {
        val films = DataManager.loadFilms(this)
        filmAdapter.submitList(films)
    }

    fun onContactsClick(view: android.view.View) {
        val intent = Intent(this, ContactsActivity::class.java)
        startActivity(intent)
    }
}