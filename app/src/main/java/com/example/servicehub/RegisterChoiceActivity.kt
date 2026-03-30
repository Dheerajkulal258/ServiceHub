package com.example.servicehub

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class RegisterChoiceActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register_choice)

        findViewById<Button>(R.id.btnUser).setOnClickListener {
            startActivity(Intent(this, UserRegisterActivity::class.java))
        }

        findViewById<Button>(R.id.btnWorker).setOnClickListener {
            startActivity(Intent(this, WorkerRegisterActivity::class.java))
        }
    }
}