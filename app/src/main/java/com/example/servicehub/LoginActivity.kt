package com.example.servicehub

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.*

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val email = findViewById<EditText>(R.id.email)
        val password = findViewById<EditText>(R.id.password)
        val loginBtn = findViewById<Button>(R.id.loginBtn)
        val registerBtn = findViewById<Button>(R.id.registerBtn)

        val db = FirebaseDatabase.getInstance().getReference("users")

        loginBtn.setOnClickListener {

            val userEmail = email.text.toString().trim()
            val userPassword = password.text.toString().trim()

            // 🔥 VALIDATION
            if (userEmail.isEmpty()) {
                email.error = "Email required"
                email.requestFocus()
                return@setOnClickListener
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(userEmail).matches()) {
                email.error = "Enter valid email"
                email.requestFocus()
                return@setOnClickListener
            }

            if (userPassword.isEmpty()) {
                password.error = "Password required"
                password.requestFocus()
                return@setOnClickListener
            }

            if (userPassword.length < 6) {
                password.error = "Minimum 6 characters"
                password.requestFocus()
                return@setOnClickListener
            }

            // 🔥 ADMIN LOGIN (same password)
            if (userPassword == "123456") {

                when (userEmail) {

                    "electrician@admin.com" -> {
                        val i = Intent(this, AdminHomeActivity::class.java)
                        i.putExtra("service", "Electrician")
                        startActivity(i)
                        return@setOnClickListener
                    }

                    "painter@admin.com" -> {
                        val i = Intent(this, AdminHomeActivity::class.java)
                        i.putExtra("service", "Painter")
                        startActivity(i)
                        return@setOnClickListener
                    }

                    "plumber@admin.com" -> {
                        val i = Intent(this, AdminHomeActivity::class.java)
                        i.putExtra("service", "Plumber")
                        startActivity(i)
                        return@setOnClickListener
                    }
                }
            }

            // 🔥 USER LOGIN FROM FIREBASE
            db.addListenerForSingleValueEvent(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {

                    var found = false

                    for (userSnap in snapshot.children) {
                        val e = userSnap.child("email").value.toString()
                        val p = userSnap.child("password").value.toString()

                        if (e == userEmail && p == userPassword) {
                            found = true
                            break
                        }
                    }

                    if (found) {

                        // ✅ SAVE USER SESSION
                        val prefs = getSharedPreferences("user", MODE_PRIVATE)
                        prefs.edit().putString("email", userEmail).apply()

                        Toast.makeText(this@LoginActivity, "Login Successful ✅", Toast.LENGTH_SHORT).show()
                        startActivity(Intent(this@LoginActivity, ServiceSelectionActivity::class.java))
                        finish()
                    } else {
                        Toast.makeText(this@LoginActivity, "Invalid Credentials ❌", Toast.LENGTH_SHORT).show()
                    }
                }

                override fun onCancelled(error: DatabaseError) {}
            })
        }

        // 🔥 REGISTER BUTTON
        registerBtn.setOnClickListener {
            startActivity(Intent(this, UserRegisterActivity::class.java))
        }
    }
}