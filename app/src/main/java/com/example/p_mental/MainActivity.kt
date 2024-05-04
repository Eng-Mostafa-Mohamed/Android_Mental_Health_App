package com.example.p_mental

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.VideoView
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity() {

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val videoView = findViewById<VideoView>(R.id.v_backgrond)

        // Set the path to the video file
        val videoPath = "android.resource://" + this.packageName + "/" + R.raw.begainvedio

        val videouri: Uri = Uri.parse(videoPath)

        videoView.setVideoURI(videouri)
        videoView.start()
        videoView.setOnCompletionListener {
            val intent = Intent(this,begain2::class.java)
            startActivity(intent)
            finish()
        }
    }

}