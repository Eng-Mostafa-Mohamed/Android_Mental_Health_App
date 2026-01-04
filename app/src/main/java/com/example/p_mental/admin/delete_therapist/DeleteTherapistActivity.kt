package com.example.p_mental.admin.delete_therapist

import android.annotation.SuppressLint
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import com.example.p_mental.R
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.*

class DeleteTherapistActivity : AppCompatActivity() {
    private lateinit var editTextTherapistName: EditText
    private lateinit var buttonDeleteTherapist: Button
    private lateinit var databaseReference: DatabaseReference

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_delete_therapist)

        editTextTherapistName = findViewById(R.id.editTextTherapistName)
        buttonDeleteTherapist = findViewById(R.id.buttonDeleteTherapist)

        // Initialize Firebase Database reference
        databaseReference = FirebaseDatabase.getInstance().reference.child("our_therapists")

        buttonDeleteTherapist.setOnClickListener {
            val therapistName = editTextTherapistName.text.toString().trim()
            if (therapistName.isNotEmpty()) {
                deleteTherapist(therapistName)
            } else {
                Toast.makeText(this, "Please enter therapist name", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun deleteTherapist(name: String) {
        // Check if therapist exists
        databaseReference.orderByChild("name").equalTo(name)
            .addListenerForSingleValueEvent(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    if (snapshot.exists()) {
                        for (childSnapshot in snapshot.children) {
                            // Delete therapist node
                            childSnapshot.ref.removeValue()
                        }
                        Toast.makeText(this@DeleteTherapistActivity, "Therapist deleted", Toast.LENGTH_SHORT).show()
                    } else {
                        Toast.makeText(this@DeleteTherapistActivity, "Therapist not found", Toast.LENGTH_SHORT).show()
                    }
                }

                override fun onCancelled(error: DatabaseError) {
                    Toast.makeText(this@DeleteTherapistActivity, "Failed to delete therapist: ${error.message}", Toast.LENGTH_SHORT).show()
                }
            })
    }
}