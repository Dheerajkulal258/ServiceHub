package com.example.servicehub

import android.graphics.Color
import android.os.Bundle
import android.view.ViewGroup
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.*

class PainterAdminActivity : AppCompatActivity() {

    lateinit var container: LinearLayout
    lateinit var db: DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_painter_admin)

        container = findViewById(R.id.container)
        db = FirebaseDatabase.getInstance().getReference("bookings")

        db.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {

                container.removeAllViews()

                for (snap in snapshot.children) {

                    val service = snap.child("service").value.toString()

                    if (service.trim().equals("Painter", true)) {

                        val id = snap.key.toString()
                        val name = snap.child("name").value.toString()
                        val address = snap.child("address").value.toString()
                        val date = snap.child("date").value.toString()
                        val time = snap.child("time").value.toString()
                        val status = snap.child("status").value.toString()

                        val card = createCard(name, address, date, time, status, id)
                        container.addView(card)
                    }
                }
            }

            override fun onCancelled(error: DatabaseError) {}
        })
    }

    private fun createCard(
        name: String,
        address: String,
        date: String,
        time: String,
        status: String,
        id: String
    ): LinearLayout {

        val card = LinearLayout(this)
        card.orientation = LinearLayout.VERTICAL
        card.setPadding(20, 20, 20, 20)
        card.setBackgroundColor(Color.WHITE)

        val params = LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        )
        params.setMargins(0, 0, 0, 20)
        card.layoutParams = params

        val text = TextView(this)
        text.text = "👤 $name\n📍 $address\n📅 $date\n⏰ $time\n📌 Status: $status"
        text.textSize = 16f

        // 🎨 Optional: color based on status
        if (status.equals("Approved", true)) {
            text.setTextColor(Color.parseColor("#2E7D32")) // green
        } else if (status.equals("Rejected", true)) {
            text.setTextColor(Color.RED)
        }

        card.addView(text)

        // ✅ SHOW BUTTONS ONLY IF PENDING
        if (status.equals("Pending", true)) {

            val approveBtn = Button(this)
            approveBtn.text = "Accept"
            approveBtn.setBackgroundColor(Color.GREEN)

            val rejectBtn = Button(this)
            rejectBtn.text = "Reject"
            rejectBtn.setBackgroundColor(Color.RED)

            approveBtn.setOnClickListener {
                db.child(id).child("status").setValue("Approved")
            }

            rejectBtn.setOnClickListener {
                db.child(id).child("status").setValue("Rejected")
            }

            card.addView(approveBtn)
            card.addView(rejectBtn)
        }

        return card
    }
}