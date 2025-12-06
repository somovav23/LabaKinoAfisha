package com.example.labakinoafisha.ui.screens

import android.content.Intent
import android.graphics.Color
import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SwitchCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.labakinoafisha.R
import com.example.labakinoafisha.data.models.DataManager
import com.example.labakinoafisha.ui.adapters.FilmAdapter
import com.example.labakinoafisha.utils.LocaleHelper
import java.util.Locale

class MainActivity : AppCompatActivity() {
    private lateinit var filmsRecyclerView: RecyclerView
    private lateinit var filmAdapter: FilmAdapter
    private lateinit var languageSwitch: SwitchCompat
    private lateinit var languageText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val language = LocaleHelper.getCurrentLanguage(this)
        setAppLocale(language)

        window.statusBarColor = Color.parseColor("#121212")
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
        }

        setContentView(R.layout.activity_main)

        setupRecyclerView()
        loadFilms()
        setupLanguageSwitch()
    }

    private fun setAppLocale(language: String) {
        val locale = Locale(language)
        Locale.setDefault(locale)

        val config = resources.configuration
        config.setLocale(locale)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            createConfigurationContext(config)
        }

        resources.updateConfiguration(config, resources.displayMetrics)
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

    private fun setupLanguageSwitch() {
        languageSwitch = findViewById(R.id.languageSwitch)
        languageText = findViewById(R.id.languageText)

        val currentLanguage = LocaleHelper.getCurrentLanguage(this)
        val isEnglish = currentLanguage == "en"

        languageSwitch.isChecked = isEnglish
        languageText.text = if (isEnglish) getString(R.string.language_eng) else getString(R.string.language_ru)

        languageSwitch.setOnCheckedChangeListener { _, isChecked ->
            val newLanguage = if (isChecked) "en" else "ru"
            LocaleHelper.saveLanguage(this, newLanguage)
            finish()
            startActivity(Intent(this, MainActivity::class.java))
        }
    }

    fun onContactsClick(view: View) {
        val intent = Intent(this, ContactsActivity::class.java)
        startActivity(intent)
    }
}