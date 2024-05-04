package com.example.p_mental

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class forgetpass : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_forgetpass)
        val emailEditText = findViewById<EditText>(R.id.email)
        val getpassword = findViewById<Button>(R.id.getpass)

        getpassword.setOnClickListener {
            val userEmail = emailEditText.text.toString()

            val auth = FirebaseAuth.getInstance()
            auth.sendPasswordResetEmail(userEmail)
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        // Password reset email sent successfully
                        // You can show a success message to the user
                    } else {
                        // An error occurred
                        // You can display an error message to the user or handle the error appropriately
                    }
                }
        }
    }
}