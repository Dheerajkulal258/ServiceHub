package com.example.servicehub

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class ServiceSelectionActivity : AppCompatActivity() {

    var selectedService = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_service_selection)

        val elec = findViewById<LinearLayout>(R.id.elecCard)
        val painter = findViewById<LinearLayout>(R.id.painterCard)
        val plumber = findViewById<LinearLayout>(R.id.plumberCard)
        val btn = findViewById<Button>(R.id.continueBtn)
        val historyBtn = findViewById<Button>(R.id.historyBtn)

        // 🔥 Function to reset all cards
        fun resetSelection() {
            elec.setBackgroundColor(Color.WHITE)
            painter.setBackgroundColor(Color.WHITE)
            plumber.setBackgroundColor(Color.WHITE)
        }

        // 🔥 Function to highlight selected card
        fun selectCard(card: LinearLayout) {
            resetSelection()
            card.setBackgroundColor(Color.parseColor("#D0F0C0")) // light green
        }

        // SELECT SERVICE
        elec.setOnClickListener {
            selectedService = "Electrician"
            selectCard(elec)
            Toast.makeText(this, "Electrician Selected", Toast.LENGTH_SHORT).show()
        }

        painter.setOnClickListener {
            selectedService = "Painter"
            selectCard(painter)
            Toast.makeText(this, "Painter Selected", Toast.LENGTH_SHORT).show()
        }

        plumber.setOnClickListener {
            selectedService = "Plumber"
            selectCard(plumber)
            Toast.makeText(this, "Plumber Selected", Toast.LENGTH_SHORT).show()
        }

        // CONTINUE BUTTON
        btn.setOnClickListener {
            if (selectedService.isEmpty()) {
                Toast.makeText(this, "Please select a service", Toast.LENGTH_SHORT).show()
            } else {
                val i = Intent(this, BookingActivity::class.java)
                i.putExtra("service", selectedService)
                startActivity(i)
            }
        }

        // MY BOOKINGS
        historyBtn.setOnClickListener {
            startActivity(Intent(this, UserBookingsActivity::class.java))
        }
    }
}