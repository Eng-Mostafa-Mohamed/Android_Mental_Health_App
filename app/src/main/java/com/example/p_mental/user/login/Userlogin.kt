package com.example.p_mental.user_login

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.p_mental.R
import com.example.p_mental.forget_password.forgetpass
import com.example.p_mental.home.screens.home
import com.example.p_mental.user_signup.sign
import com.google.firebase.auth.FirebaseAuth

class userlogin : AppCompatActivity() {
    private lateinit var useremail: EditText
    private lateinit var userpassword: EditText
    private lateinit var signUpButton: Button
    private lateinit var forget: Button
    private lateinit var firebaseAuth: FirebaseAuth

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_userlogin)
        val Classsign = findViewById<Button>(R.id.b_sign)

        //---------------------
        Classsign.setOnClickListener {
            val intent = Intent(this, sign::class.java)
            startActivity(intent)
        }
        firebaseAuth = FirebaseAuth.getInstance()

        signUpButton = findViewById<Button>(R.id.login)
        forget = findViewById<Button>(R.id.forget)
        useremail = findViewById<EditText>(R.id.useremail)
        userpassword = findViewById<EditText>(R.id.userpassword)

        forget.setOnClickListener {
            val intent2 = Intent(this, forgetpass::class.java)
            startActivity(intent2)
        }

        signUpButton.setOnClickListener {

            val email = useremail.text.toString().trim()
            val password = userpassword.text.toString()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this@userlogin, "Please fill in all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Sign in user with email and password
            firebaseAuth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        // Authentication successful, navigate to the next activity
                        val intent = Intent(applicationContext, home::class.java)
                        startActivity(intent)
                        finish()
                    } else {
                        // Sign-in failed, display error message
                        Toast.makeText(this@userlogin, "Log-in failed: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
                    }
                }
        }
    }
}