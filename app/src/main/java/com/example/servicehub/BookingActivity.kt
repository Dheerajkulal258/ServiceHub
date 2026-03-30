package com.example.servicehub

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.FirebaseDatabase

class BookingActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_booking)

        val serviceText = findViewById<TextView>(R.id.serviceName)
        val name = findViewById<EditText>(R.id.name)
        val address = findViewById<EditText>(R.id.address)
        val date = findViewById<EditText>(R.id.date)
        val time = findViewById<EditText>(R.id.time)
        val btn = findViewById<Button>(R.id.bookBtn)

        // 🔥 GET LOGGED USER EMAIL
        val prefs = getSharedPreferences("user", MODE_PRIVATE)
        val userEmail = prefs.getString("email", "") ?: ""

        // Get selected service
        val service = intent.getStringExtra("service") ?: ""
        serviceText.text = "Service: $service"

        // 📅 DATE PICKER (with validation)
        date.setOnClickListener {

            val calendar = java.util.Calendar.getInstance()

            val year = calendar.get(java.util.Calendar.YEAR)
            val month = calendar.get(java.util.Calendar.MONTH)
            val day = calendar.get(java.util.Calendar.DAY_OF_MONTH)

            val picker = android.app.DatePickerDialog(
                this,
                { _, y, m, d ->

                    val selectedCal = java.util.Calendar.getInstance()
                    selectedCal.set(y, m, d)

                    val today = java.util.Calendar.getInstance()

                    // ❌ BLOCK PAST DATES
                    if (selectedCal.before(today)) {
                        Toast.makeText(this, "Cannot select past date", Toast.LENGTH_SHORT).show()
                        return@DatePickerDialog
                    }

                    // ❌ BLOCK SUNDAY
                    if (selectedCal.get(java.util.Calendar.DAY_OF_WEEK) == java.util.Calendar.SUNDAY) {
                        Toast.makeText(this, "Sunday not available", Toast.LENGTH_SHORT).show()
                        return@DatePickerDialog
                    }

                    // ✅ VALID DATE
                    date.setText("$d/${m + 1}/$y")

                },
                year,
                month,
                day
            )

            // 🔥 Disable past dates in UI
            picker.datePicker.minDate = System.currentTimeMillis()

            picker.show()
        }

        // ⏰ TIME PICKER (9 AM – 5 PM only)
        time.setOnClickListener {
            val calendar = java.util.Calendar.getInstance()
            val picker = android.app.TimePickerDialog(
                this,
                { _, h, m ->

                    if (h < 9 || h >= 17) {
                        Toast.makeText(this, "Select time between 9 AM and 5 PM", Toast.LENGTH_LONG).show()
                        return@TimePickerDialog
                    }

                    time.setText(String.format("%02d:%02d", h, m))
                },
                calendar.get(java.util.Calendar.HOUR_OF_DAY),
                calendar.get(java.util.Calendar.MINUTE),
                true
            )
            picker.show()
        }

        // 🚀 BOOK BUTTON
        btn.setOnClickListener {

            val userName = name.text.toString().trim()
            val userAddress = address.text.toString().trim()
            val userDate = date.text.toString().trim()
            val userTime = time.text.toString().trim()

            // ✅ VALIDATION
            if (userName.isEmpty()) {
                name.error = "Name required"
                name.requestFocus()
                return@setOnClickListener
            }

            if (userName.length < 3) {
                name.error = "Enter valid name"
                name.requestFocus()
                return@setOnClickListener
            }

            if (userAddress.isEmpty()) {
                address.error = "Address required"
                address.requestFocus()
                return@setOnClickListener
            }

            if (userAddress.length < 5) {
                address.error = "Enter full address"
                address.requestFocus()
                return@setOnClickListener
            }

            if (userDate.isEmpty()) {
                date.error = "Select date of service"
                return@setOnClickListener
            }

            if (userTime.isEmpty()) {
                time.error = "Select time of service"
                return@setOnClickListener
            }

            // 🔥 EXTRA TIME CHECK
            val hour = userTime.split(":")[0].toInt()
            if (hour < 9 || hour >= 17) {
                time.error = "Booking allowed only between 9 AM - 5 PM"
                time.requestFocus()
                return@setOnClickListener
            }

            // 🔥 FIREBASE SAVE
            val db = FirebaseDatabase.getInstance().getReference("bookings")
            val id = db.push().key ?: return@setOnClickListener

            val booking = mapOf(
                "id" to id,
                "name" to userName,
                "email" to userEmail,
                "address" to userAddress,
                "date" to userDate,
                "time" to userTime,
                "service" to service,
                "status" to "Pending"
            )

            db.child(id).setValue(booking)
                .addOnSuccessListener {

                    Toast.makeText(this, "Booking Confirmed ✅", Toast.LENGTH_LONG).show()

                    val intent = Intent(this, ServiceSelectionActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
                    startActivity(intent)

                    finish()
                }
                .addOnFailureListener {
                    Toast.makeText(this, "Booking Failed ❌", Toast.LENGTH_SHORT).show()
                }
        }
    }
}