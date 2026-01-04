package com.example.p_mental.admin.sign_up

import android.annotation.SuppressLint
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import com.example.p_mental.R
import com.example.p_mental.home.admin_home.psyhome
import com.google.android.gms.tasks.OnCompleteListener
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class psysign : AppCompatActivity() {
    private val firebaseAuth: FirebaseAuth = FirebaseAuth.getInstance()
    var firebasetherapist: FirebaseUser? = null // Initializing as null
    val databaseReference: DatabaseReference = FirebaseDatabase.getInstance().getReference().child("therapist")

    private lateinit var emailEditText: EditText
    private lateinit var passwordEditText: EditText
    private lateinit var signUpButton: Button
    private lateinit var database: FirebaseDatabase

    // Add a boolean variable to indicate therapist status
    private var is_therapist: Boolean = true

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_psysign)

        emailEditText = findViewById(R.id.emailEditText)
        passwordEditText = findViewById(R.id.passwordEditText)
        signUpButton = findViewById(R.id.signUpButton)
        database = FirebaseDatabase.getInstance()

        signUpButton.setOnClickListener {

            val psypass: String = passwordEditText.text.toString().trim()
            val psyemail: String = emailEditText.text.toString().trim()

            if (psyemail.isEmpty() || psypass.isEmpty() ) {
                Toast.makeText(this@psysign, "Please fill in all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Validate email format
            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(psyemail).matches()) {
                Toast.makeText(this@psysign, "Invalid email address", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Check if password meets criteria (e.g., length)
            if (psypass.length < 6) {
                Toast.makeText(this@psysign, "Password must be at least 6 characters long", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            firebaseAuth.createUserWithEmailAndPassword(psyemail, psypass).addOnCompleteListener(
                OnCompleteListener { task ->
                    if (task.isSuccessful) {
                        firebasetherapist = task.result?.user
                        firebasetherapist?.let {
                            val newpsy: DatabaseReference = databaseReference.child(it.uid)
                            // Store user details in the database
                            newpsy.child("email").setValue(psyemail)
                            newpsy.child("is_therapist").setValue(is_therapist) // Set is_therapist to true

                            // Redirect to home activity
                            val intent = Intent(applicationContext, psyhome::class.java)
                            startActivity(intent)

                            Toast.makeText(this@psysign, "Registration successful", Toast.LENGTH_SHORT).show()
                        }
                    } else {
                        // Handle registration failure
                        Toast.makeText(this@psysign, "Registration failed: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
                    }
                })
        }
    }
}