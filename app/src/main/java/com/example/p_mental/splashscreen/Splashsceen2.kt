package com.example.p_mental.splashscreen

import android.annotation.SuppressLint
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import com.example.p_mental.admin.login.Psylogin
import com.example.p_mental.R
import com.example.p_mental.user_login.userlogin

class splashsceen2 : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_begain2)
        val user = findViewById<Button>(R.id.sign_as_user)
        val Psychotherapist= findViewById<Button>(R.id.sign_as_Psychotherapist)

        user.setOnClickListener {
            val intent = Intent(applicationContext, userlogin::class.java)
            startActivity(intent)
        }
        Psychotherapist.setOnClickListener {
            val intent = Intent(applicationContext, Psylogin::class.java)
            startActivity(intent)
        }

    }}
