package com.example.servicehub

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AdminVerificationActivity : AppCompatActivity() {

    lateinit var workerList: ListView

    val workers = arrayOf(
        "Ravi - Electrician",
        "Amit - Painter",
        "Rahul - Plumber"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_verification)

        workerList = findViewById(R.id.workerList)

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            workers
        )

        workerList.adapter = adapter

        workerList.setOnItemClickListener { _, _, position, _ ->

            Toast.makeText(
                this,
                workers[position] + " Approved ✅",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}