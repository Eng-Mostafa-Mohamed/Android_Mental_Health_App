package com.example.p_mental

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import com.google.android.gms.tasks.OnCompleteListener
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class sign : AppCompatActivity() {
    private val firebaseAuth: FirebaseAuth = FirebaseAuth.getInstance()
    var firebaseUser: FirebaseUser? = firebaseAuth.currentUser
    val databaseReference: DatabaseReference = FirebaseDatabase.getInstance().getReference().child("users")

    // Add a boolean variable to indicate therapist status, initialized to false
    private var is_therapist: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sign)

        val name = findViewById<EditText>(R.id.name)
        val pass = findViewById<EditText>(R.id.pass)
        val phone = findViewById<EditText>(R.id.phone)
        val email = findViewById<EditText>(R.id.email)
        val sign2 = findViewById<Button>(R.id.sign2)

        sign2.setOnClickListener {
            val uname: String = name.text.toString().trim()
            val upass: String = pass.text.toString().trim()
            val uphone: String = phone.text.toString().trim()
            val uemail: String = email.text.toString().trim()

            firebaseAuth.createUserWithEmailAndPassword(uemail, upass).addOnCompleteListener(
                OnCompleteListener { task ->
                    if (task.isSuccessful) {
                        firebaseUser = task.result?.user
                        firebaseUser?.let {
                            val newuser: DatabaseReference = databaseReference.child(it.uid)
                            // Store user details in the database
                            newuser.child("name").setValue(uname)
                            newuser.child("pass").setValue(upass)
                            newuser.child("phone").setValue(uphone)
                            newuser.child("email").setValue(uemail)
                            newuser.child("is_therapist").setValue(is_therapist) // Set is_therapist to false

                            val intent = Intent(applicationContext, home::class.java)
                            startActivity(intent)

                            Toast.makeText(this@sign, "Registration successful", Toast.LENGTH_SHORT).show()
                        }
                    }
                })
        }
    }
}