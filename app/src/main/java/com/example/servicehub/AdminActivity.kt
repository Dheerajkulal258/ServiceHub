package com.example.servicehub

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class AdminActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val tv = TextView(this)
        setContentView(tv)

        val db = DBHelper(this)
        val cursor = db.getPendingWorkers()

        var data = "Pending Workers:\n\n"

        while (cursor.moveToNext()) {
            val id = cursor.getInt(0)
            val name = cursor.getString(1)

            data += "ID: $id Name: $name\n"

            db.approveWorker(id) // auto approve for demo
        }

        tv.text = data
    }
}