package com.example.servicehub

import android.graphics.Color
import android.os.Bundle
import android.view.ViewGroup
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.*

class UserBookingsActivity : AppCompatActivity() {

    lateinit var container: LinearLayout
    lateinit var db: DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_user_bookings)

        container = findViewById(R.id.container)
        db = FirebaseDatabase.getInstance().getReference("bookings")

        // ✅ ADD HEADING
        val heading = TextView(this)
        heading.text = "My Bookings"
        heading.textSize = 22f
        heading.setTextColor(Color.BLACK)
        heading.setPadding(0, 0, 0, 20)
        container.addView(heading)

        // ✅ GET LOGGED USER EMAIL
        val prefs = getSharedPreferences("user", MODE_PRIVATE)
        val currentEmail = prefs.getString("email", "")

        db.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {

                container.removeAllViews()

                // 🔥 ADD HEADING AGAIN AFTER CLEAR
                container.addView(heading)

                var hasData = false

                for (snap in snapshot.children) {

                    val email = snap.child("email").value?.toString()?.trim()

                    // 🔥 FILTER ONLY CURRENT USER
                    if (email == currentEmail) {

                        hasData = true

                        val service = snap.child("service").value.toString()
                        val date = snap.child("date").value.toString()
                        val time = snap.child("time").value.toString()
                        val address = snap.child("address").value.toString()
                        val status = snap.child("status").value.toString()

                        val card = LinearLayout(this@UserBookingsActivity)
                        card.orientation = LinearLayout.VERTICAL
                        card.setPadding(20, 20, 20, 20)
                        card.setBackgroundColor(Color.WHITE)

                        val params = LinearLayout.LayoutParams(
                            ViewGroup.LayoutParams.MATCH_PARENT,
                            ViewGroup.LayoutParams.WRAP_CONTENT
                        )
                        params.setMargins(0, 0, 0, 20)
                        card.layoutParams = params

                        val text = TextView(this@UserBookingsActivity)
                        text.text =
                            "🛠 Service: $service\n📍 Address: $address\n📅 Date: $date\n⏰ Time: $time\n📌 Status: $status"
                        text.textSize = 16f

                        // 🎨 STATUS COLOR
                        when (status) {
                            "Approved" -> text.setTextColor(Color.GREEN)
                            "Rejected" -> text.setTextColor(Color.RED)
                            else -> text.setTextColor(Color.BLACK)
                        }

                        card.addView(text)
                        container.addView(card)
                    }
                }

                // ❌ IF NO BOOKINGS
                if (!hasData) {
                    val emptyText = TextView(this@UserBookingsActivity)
                    emptyText.text = "No bookings found"
                    emptyText.textSize = 16f
                    emptyText.setTextColor(Color.GRAY)
                    container.addView(emptyText)
                }
            }

            override fun onCancelled(error: DatabaseError) {}
        })
    }
}