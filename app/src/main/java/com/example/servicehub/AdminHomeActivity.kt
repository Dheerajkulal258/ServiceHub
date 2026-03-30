package com.example.servicehub

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class AdminHomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_home)

        val btn = findViewById<Button>(R.id.viewRequestsBtn)

        val service = intent.getStringExtra("service")

        btn.setOnClickListener {

            when (service) {
                "Electrician" -> {
                    startActivity(Intent(this, ElectricianAdminActivity::class.java))
                }
                "Painter" -> {
                    startActivity(Intent(this, PainterAdminActivity::class.java))
                }
                "Plumber" -> {
                    startActivity(Intent(this, PlumberAdminActivity::class.java))
                }
            }
        }
    }
}