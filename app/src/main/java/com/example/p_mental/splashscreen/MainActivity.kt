package com.example.p_mental.splashscreen

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.widget.ProgressBar
import androidx.appcompat.app.AppCompatActivity
import com.example.p_mental.R


class MainActivity : AppCompatActivity() {

    private val SPLASH_DELAY: Long = 2000 // 3 seconds
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val progressBar: ProgressBar = findViewById(R.id.progressBar)
        progressBar.visibility = ProgressBar.VISIBLE
        Handler().postDelayed({
            // Start the next activity after the delay
            startActivity(Intent(this, splashsceen2 ::class.java))
            finish() // Finish this activity to prevent the user from coming back to it
        }, SPLASH_DELAY)
    }
}