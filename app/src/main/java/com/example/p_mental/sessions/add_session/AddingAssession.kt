package com.example.p_mental.sessions.add_session

import android.annotation.SuppressLint
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import com.example.p_mental.R
import com.example.p_mental.Session
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import java.util.*

class AddingAssession : AppCompatActivity() {

    private lateinit var doctorNameEditText: EditText
    private lateinit var dateEditText: EditText
    private lateinit var timeEditText: EditText
    private lateinit var addButton: Button

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_adding_assession)

        doctorNameEditText = findViewById(R.id.doctorNameEditText)
        dateEditText = findViewById(R.id.dateEditText)
        timeEditText = findViewById(R.id.timeEditText)
        addButton = findViewById(R.id.addButton)

        addButton.setOnClickListener {
            addSessionToDatabase()
        }
    }

    private fun addSessionToDatabase() {
        val doctorName = doctorNameEditText.text.toString().trim()
        val date = dateEditText.text.toString().trim()
        val time = timeEditText.text.toString().trim()
        val bookedbyname=""
        val bookedbyemail=""
        val bookedbynumber=""
        if (doctorName.isEmpty() || date.isEmpty() || time.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            return
        }

        val sessionId = UUID.randomUUID().toString() // Generate unique session ID
        val session = Session(sessionId, date, time, doctorName)

        val databaseReference = FirebaseDatabase.getInstance().getReference("sessions")
        databaseReference.child(sessionId).setValue(session)
            .addOnSuccessListener {
                // After successfully adding session to Firebase, retrieve the session data
                // to ensure that the isBooked property is correctly set based on database
                databaseReference.child(sessionId).addListenerForSingleValueEvent(object :
                    ValueEventListener {
                    override fun onDataChange(dataSnapshot: DataSnapshot) {
                        val retrievedSession = dataSnapshot.getValue(Session::class.java)
                        retrievedSession?.let {
                            // Set the isBooked property based on the data retrieved from Firebase
                            // For example, if session is booked in the database, set isBooked to true
                            // Otherwise, keep it as false (it's already initialized to false by default)
                            retrievedSession.isBooked = false // Initialize isBooked to false by default
                        }
                    }

                    override fun onCancelled(databaseError: DatabaseError) {
                        // Handle error
                    }
                })

                Toast.makeText(this, "Session added successfully", Toast.LENGTH_SHORT).show()
                // Clear input fields after adding session
                doctorNameEditText.setText("")
                dateEditText.setText("")
                timeEditText.setText("")
            }
            .addOnFailureListener {
                Toast.makeText(this, "Failed to add session", Toast.LENGTH_SHORT).show()
            }
    }
}