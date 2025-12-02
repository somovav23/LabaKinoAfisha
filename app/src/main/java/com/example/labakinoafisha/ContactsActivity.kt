package com.example.labakinoafisha

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView

class ContactsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_contacts)

        displayCinemaInfo()
    }

    private fun displayCinemaInfo() {
        val cinema = DataManager.loadCinemaInfo(this)

        findViewById<TextView>(R.id.cinemaName).text = cinema.name
        findViewById<TextView>(R.id.cinemaAddress).text = cinema.address
        findViewById<TextView>(R.id.cinemaPhone).text = cinema.phone
        findViewById<TextView>(R.id.cinemaHours).text = cinema.workingHours
        findViewById<TextView>(R.id.cinemaDescription).text = cinema.description
    }
}