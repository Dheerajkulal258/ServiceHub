package com.example.servicehub

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class WorkerRegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_worker_register)

        val db = DBHelper(this)

        val name = findViewById<EditText>(R.id.etName)
        val phone = findViewById<EditText>(R.id.etPhone)
        val spinner = findViewById<Spinner>(R.id.spinnerService)

        val services = arrayOf("Select Work", "Electrician", "Plumber", "Painter")
        spinner.adapter = ArrayAdapter(this,
            android.R.layout.simple_spinner_dropdown_item, services)

        findViewById<Button>(R.id.btnRegister).setOnClickListener {

            val service = spinner.selectedItem.toString()

            if (service == "Select Work") {
                Toast.makeText(this, "Select service", Toast.LENGTH_SHORT).show()
            } else {
                db.insertWorker(name.text.toString(), phone.text.toString(), service)
                Toast.makeText(this, "Registered (Wait for approval)", Toast.LENGTH_LONG).show()
            }
            finish()
        }
    }
}