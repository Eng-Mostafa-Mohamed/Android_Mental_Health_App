package com.example.p_mental.user_signup

import android.annotation.SuppressLint
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Handler
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import com.example.p_mental.R
import com.example.p_mental.home.screens.home
import com.example.p_mental.user_login.userlogin
import com.google.android.gms.tasks.OnCompleteListener
import com.google.firebase.FirebaseException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class sign : AppCompatActivity() {
    private val firebaseAuth: FirebaseAuth = FirebaseAuth.getInstance()
    private var firebaseUser: FirebaseUser? = null
    private val databaseReference: DatabaseReference = FirebaseDatabase.getInstance().getReference().child("users")

    // Add a boolean variable to indicate therapist status, initialized to false
    private var is_therapist: Boolean = false

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sign)

        val name = findViewById<EditText>(R.id.name)
        val pass = findViewById<EditText>(R.id.pass)
        val phone = findViewById<EditText>(R.id.phone)
        val email = findViewById<EditText>(R.id.email)
        val sign2 = findViewById<Button>(R.id.sign2)
        val login = findViewById<Button>(R.id.login)
        login.setOnClickListener {
            val intent = Intent(applicationContext, userlogin::class.java)
            startActivity(intent)
        }

        sign2.setOnClickListener {
            val uname: String = name.text.toString().trim()
            val upass: String = pass.text.toString().trim()
            val uphone: String = phone.text.toString().trim()
            val uemail: String = email.text.toString().trim()

            // ...

            firebaseAuth.createUserWithEmailAndPassword(uemail, upass)
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        firebaseUser = firebaseAuth.currentUser

                        firebaseUser?.let { user ->
                            user.sendEmailVerification()
                                .addOnCompleteListener { verificationTask ->
                                    if (verificationTask.isSuccessful) {
                                        Toast.makeText(
                                            this@sign,
                                            "Verification email sent. Please check your email and verify your account.",
                                            Toast.LENGTH_LONG
                                        ).show()

                                        val handler = Handler()
                                        val runnable = object : Runnable {
                                            override fun run() {
                                                user.reload()
                                                    .addOnCompleteListener { reloadTask ->
                                                        if (reloadTask.isSuccessful) {
                                                            if (user.isEmailVerified) {
                                                                handler.removeCallbacks(this)

                                                                val newuser: DatabaseReference =
                                                                    databaseReference.child(user.uid)
                                                                newuser.child("name").setValue(uname)
                                                                newuser.child("pass").setValue(upass)
                                                                newuser.child("phone").setValue(uphone)
                                                                newuser.child("email").setValue(uemail)
                                                                newuser.child("is_therapist")
                                                                    .setValue(is_therapist) // Set is_therapist to false

                                                                Toast.makeText(
                                                                    this@sign,
                                                                    "Registration successful",
                                                                    Toast.LENGTH_SHORT
                                                                ).show()

                                                                val intent = Intent(
                                                                    applicationContext,
                                                                    home::class.java
                                                                )
                                                                startActivity(intent)
                                                                finish()
                                                            } else {
                                                                handler.postDelayed(this, 1000) // Check again after 1 second
                                                            }
                                                        }
                                                    }
                                            }
                                        }

                                        handler.postDelayed(runnable, 1000) // Start checking after 1 second
                                    } else {
                                        Toast.makeText(
                                            this@sign,
                                            "Failed to send verification email",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    }
                                }
                        }
                    } else {
                        Toast.makeText(
                            this@sign,
                            "Registration failed: ${task.exception?.message}",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
        }
    }

    // Function to validate email address
    private fun isValidEmail(email: String): Boolean {
        return android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }
}