package com.example.p_mental

import android.annotation.SuppressLint
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class psyhome : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_psyhome)
        val Addsession = findViewById<Button>(R.id.addingsessions)
        val Viewsession= findViewById<Button>(R.id.viewsession)
        val About = findViewById<Button>(R.id.aboutus)
        val ourpsy= findViewById<Button>(R.id.ourtherapist)

        About.setOnClickListener {
            val intent = Intent(this,AboutUs::class.java)
            startActivity(intent)
        }
        ourpsy.setOnClickListener {
            val intent = Intent(this,ViewPsy ::class.java)
            startActivity(intent)
        }
        Addsession.setOnClickListener {
            val intent = Intent(this,AddingAssession::class.java)
            startActivity(intent)
        }

        Viewsession.setOnClickListener {
            val intent = Intent(this,SessionControlActivity ::class.java)
            startActivity(intent)
        }

    }
    }