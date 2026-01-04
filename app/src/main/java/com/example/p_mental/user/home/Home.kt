package com.example.p_mental.home.screens

import android.annotation.SuppressLint
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import com.example.p_mental.our_therapist.screen.DisplayTherapistsActivity
import com.example.p_mental.*
import com.example.p_mental.about_us.AboutUs
import com.example.p_mental.analysis_test.screen.Ptest
import com.example.p_mental.sessions.booking_session.screen.BookingAsession
import com.example.p_mental.sessions.usersessions.screen.MySessionsActivity

class home : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)
        val dottest = findViewById<Button>(R.id.dotest)
        val displaySessionsButton= findViewById<Button>(R.id.bookingsessions)
        val About = findViewById<Button>(R.id.aboutus)
        val ourpsy= findViewById<Button>(R.id.ourtherapist)
        val mysessions= findViewById<Button>(R.id.mysessions)

        mysessions.setOnClickListener {
            val intent = Intent(this, MySessionsActivity::class.java)
            startActivity(intent)
        }
        dottest.setOnClickListener {
            val intent = Intent(this, Ptest::class.java)
            startActivity(intent)
        }
        displaySessionsButton.setOnClickListener {
            val intent = Intent(this, BookingAsession ::class.java)
            startActivity(intent)
        }
        About.setOnClickListener {
            val intent = Intent(this, AboutUs::class.java)
            startActivity(intent)
        }
        ourpsy.setOnClickListener {
            val intent = Intent(this, DisplayTherapistsActivity ::class.java)
            startActivity(intent)
        }
    }
}
