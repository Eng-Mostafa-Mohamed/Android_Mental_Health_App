package com.example.p_mental.admin.add_therapist

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import com.example.p_mental.R
import com.example.p_mental.our_therapist.model.Therapist
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class AddTherapistActivity : AppCompatActivity() {

    private lateinit var editTextName: EditText
    private lateinit var editTextMajor: EditText
    private lateinit var editTextDescription: EditText
    private lateinit var editTextEmail: EditText
    private lateinit var buttonAddTherapist: Button

    private lateinit var databaseReference: DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_therapist)

        databaseReference = FirebaseDatabase.getInstance().getReference("our_therapists")

        editTextName = findViewById(R.id.editTextName)
        editTextMajor = findViewById(R.id.editTextMajor)
        editTextDescription = findViewById(R.id.editTextDescription)
        editTextEmail = findViewById(R.id.editTextemail)
        buttonAddTherapist = findViewById(R.id.buttonAddTherapist)

        buttonAddTherapist.setOnClickListener {
            val name = editTextName.text.toString().trim()
            val major = editTextMajor.text.toString().trim()
            val description = editTextDescription.text.toString().trim()
            val email = editTextEmail.text.toString().trim()

            if (name.isEmpty() || major.isEmpty() || description.isEmpty() || email.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
            } else if (!isValidEmail(email)) {
                Toast.makeText(this, "Please enter a valid email address", Toast.LENGTH_SHORT).show()
            } else {
                addTherapist(name, major, description, email)
            }
        }
    }

    private fun isValidEmail(email: String): Boolean {
        return Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    private fun addTherapist(name: String, major: String, description: String, email: String) {
        val therapistId = databaseReference.push().key // Generate unique ID for therapist
        therapistId?.let {
            val therapist = Therapist(name, major, description, email)
            databaseReference.child(it).setValue(therapist)
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        Toast.makeText(this, "Therapist added successfully", Toast.LENGTH_SHORT).show()
                        finish() // Close activity after adding therapist
                    } else {
                        Toast.makeText(this, "Failed to add therapist", Toast.LENGTH_SHORT).show()
                    }
                }
        }
    }
}
