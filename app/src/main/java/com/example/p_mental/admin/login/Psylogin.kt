package com.example.p_mental.admin.login

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.p_mental.R
import com.example.p_mental.forget_password.forgetpass
import com.example.p_mental.home.admin_home.psyhome
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class Psylogin : AppCompatActivity() {
    private lateinit var firebaseAuth: FirebaseAuth

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_psylogin)
        val login = findViewById<Button>(R.id.login)
        val forget = findViewById<Button>(R.id.forget)
        val psyemail = findViewById<EditText>(R.id.psyemail)
        val psypassword = findViewById<EditText>(R.id.psypassword)

        //-----------------------
        forget.setOnClickListener {
            val intent2 = Intent(this, forgetpass::class.java)
            startActivity(intent2)
        }
        //------------------------------
        firebaseAuth = FirebaseAuth.getInstance()

        login.setOnClickListener {
            val email = psyemail.text.toString().trim()
            val password = psypassword.text.toString()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this@Psylogin, "Please fill in all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Sign in user with email and password
            firebaseAuth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        // Login successful, retrieve user data from database
                        val currentUser = firebaseAuth.currentUser
                        val userId = currentUser?.uid

                        if (userId != null) {
                            val databaseReference = FirebaseDatabase.getInstance().getReference("therapist").child(userId)
                            databaseReference.addListenerForSingleValueEvent(object :
                                ValueEventListener {
                                override fun onDataChange(dataSnapshot: DataSnapshot) {
                                    val isTherapist = dataSnapshot.child("is_therapist").getValue(Boolean::class.java)
                                    if (isTherapist == true) {
                                        // User is a therapist, navigate to therapist home activity
                                        val intent = Intent(this@Psylogin, psyhome::class.java)
                                        startActivity(intent)
                                        finish()
                                    } else {
                                        // User is not a therapist, display toast message
                                        Toast.makeText(this@Psylogin, "You are not a therapist", Toast.LENGTH_SHORT).show()
                                    }
                                }

                                override fun onCancelled(databaseError: DatabaseError) {
                                    // Handle database error
                                    Toast.makeText(this@Psylogin, "Database error: ${databaseError.message}", Toast.LENGTH_SHORT).show()
                                }
                            })
                        }
                    } else {
                        // Login failed, display error message
                        val errorMessage = task.exception?.message ?: "Unknown error occurred"
                        Toast.makeText(this@Psylogin, "Login failed: $errorMessage", Toast.LENGTH_SHORT).show()
                    }
                }
        }
    }
}