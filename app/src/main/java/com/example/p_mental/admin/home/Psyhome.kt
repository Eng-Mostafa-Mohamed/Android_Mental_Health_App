package com.example.p_mental.home.admin_home

import android.annotation.SuppressLint
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import com.example.p_mental.our_therapist.screen.DisplayTherapistsActivity
import com.example.p_mental.R
import com.example.p_mental.about_us.AboutUs
import com.example.p_mental.admin.add_therapist.AddTherapistActivity
import com.example.p_mental.admin.delete_therapist.DeleteTherapistActivity
import com.example.p_mental.admin.get_user_disturbances.screen.Get_user_disturbances
import com.example.p_mental.admin.sign_up.psysign
import com.example.p_mental.sessions.add_session.AddingAssession
import com.example.p_mental.sessions.session_admin.screen.SessionControlActivity

class psyhome : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_psyhome)
        val Addsession = findViewById<Button>(R.id.addingsessions)
        val Viewsession= findViewById<Button>(R.id.viewsession)
        val About = findViewById<Button>(R.id.aboutus)
        val ourpsy= findViewById<Button>(R.id.ourtherapist)
        val add_therapist = findViewById<Button>(R.id.addtherapist)
        val add_account = findViewById<Button>(R.id.addaccount)
        val delete_therapist= findViewById<Button>(R.id.deletetherapist)
        val getuserdisturbancesval = findViewById<Button>(R.id.getuserdisturbances)


        add_account.setOnClickListener {
            val intent = Intent(this, psysign::class.java)
            startActivity(intent)
        }
        add_therapist.setOnClickListener {
            val intent = Intent(this, AddTherapistActivity::class.java)
            startActivity(intent)
        }
        delete_therapist.setOnClickListener {
            val intent = Intent(this, DeleteTherapistActivity::class.java)
            startActivity(intent)
        }
        getuserdisturbancesval.setOnClickListener {
            val intent = Intent(this, Get_user_disturbances::class.java)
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
        Addsession.setOnClickListener {
            val intent = Intent(this, AddingAssession::class.java)
            startActivity(intent)
        }

        Viewsession.setOnClickListener {
            val intent = Intent(this, SessionControlActivity ::class.java)
            startActivity(intent)
        }

    }
    }