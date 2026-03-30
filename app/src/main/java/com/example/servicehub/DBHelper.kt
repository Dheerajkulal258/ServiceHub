package com.example.servicehub

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DBHelper(context: Context) :
    SQLiteOpenHelper(context, "ServiceHubDB", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {

        db.execSQL(
            "CREATE TABLE workers(" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "name TEXT, phone TEXT, service TEXT, status TEXT)"
        )

        db.execSQL(
            "CREATE TABLE bookings(" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "user TEXT, service TEXT, date TEXT)"
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {}

    fun insertWorker(name: String, phone: String, service: String): Boolean {
        val db = writableDatabase
        val cv = ContentValues()
        cv.put("name", name)
        cv.put("phone", phone)
        cv.put("service", service)
        cv.put("status", "pending")
        return db.insert("workers", null, cv) != -1L
    }

    fun getPendingWorkers() =
        readableDatabase.rawQuery("SELECT * FROM workers WHERE status='pending'", null)

    fun approveWorker(id: Int) {
        writableDatabase.execSQL("UPDATE workers SET status='approved' WHERE id=$id")
    }

    fun insertBooking(user: String, service: String, date: String): Boolean {
        val cv = ContentValues()
        cv.put("user", user)
        cv.put("service", service)
        cv.put("date", date)
        return writableDatabase.insert("bookings", null, cv) != -1L
    }
}