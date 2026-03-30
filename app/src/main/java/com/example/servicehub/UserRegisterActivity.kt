package com.example.servicehub

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.*

class UserRegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_user_register)

        val email = findViewById<EditText>(R.id.email)
        val password = findViewById<EditText>(R.id.password)
        val registerBtn = findViewById<Button>(R.id.registerBtn)

        val db = FirebaseDatabase.getInstance().getReference("users")

        registerBtn.setOnClickListener {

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

            // 🔥 CHECK DUPLICATE EMAIL
            db.orderByChild("email").equalTo(userEmail)
                .addListenerForSingleValueEvent(object : ValueEventListener {
                    override fun onDataChange(snapshot: DataSnapshot) {

                        if (snapshot.exists()) {

                            Toast.makeText(
                                this@UserRegisterActivity,
                                "Email already registered ❌",
                                Toast.LENGTH_SHORT
                            ).show()

                        } else {

                            // ✅ SAVE USER
                            val userId = db.push().key!!

                            val userMap = HashMap<String, String>()
                            userMap["email"] = userEmail
                            userMap["password"] = userPassword

                            db.child(userId).setValue(userMap)

                            // ✅ SUCCESS MESSAGE
                            Toast.makeText(
                                this@UserRegisterActivity,
                                "Registered Successfully ✅",
                                Toast.LENGTH_SHORT
                            ).show()

                            // 🔥 NAVIGATE TO LOGIN
                            startActivity(Intent(this@UserRegisterActivity, LoginActivity::class.java))
                            finish()
                        }
                    }

                    override fun onCancelled(error: DatabaseError) {
                        Toast.makeText(
                            this@UserRegisterActivity,
                            "Database Error ❌",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                })
        }
    }
}