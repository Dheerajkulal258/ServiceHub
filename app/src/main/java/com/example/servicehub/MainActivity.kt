package com.example.servicehub

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    var selectedService = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_service_selection)

        val elec = findViewById<LinearLayout>(R.id.elecCard)
        val painter = findViewById<LinearLayout>(R.id.painterCard)
        val plumber = findViewById<LinearLayout>(R.id.plumberCard)
        val btn = findViewById<Button>(R.id.continueBtn)

        var selectedService = ""

        elec.setOnClickListener {
            selectedService = "Electrician"
            Toast.makeText(this, "Electrician Selected", Toast.LENGTH_SHORT).show()
        }

        painter.setOnClickListener {
            selectedService = "Painter"
            Toast.makeText(this, "Painter Selected", Toast.LENGTH_SHORT).show()
        }

        plumber.setOnClickListener {
            selectedService = "Plumber"
            Toast.makeText(this, "Plumber Selected", Toast.LENGTH_SHORT).show()
        }

        btn.setOnClickListener {
            if (selectedService.isEmpty()) {
                Toast.makeText(this, "Please select a service", Toast.LENGTH_SHORT).show()
            } else {
                val i = Intent(this, BookingActivity::class.java)
                i.putExtra("service", selectedService)
                startActivity(i)
            }
        }
    }
}