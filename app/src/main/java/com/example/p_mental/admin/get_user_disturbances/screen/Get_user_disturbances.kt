package com.example.p_mental.admin.get_user_disturbances.screen

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.p_mental.R
import com.example.p_mental.admin.get_user_disturbances.adapter.UserDisturbancesAdapter
import com.example.p_mental.disturbances.model.Disturbance
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.*

class Get_user_disturbances : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: UserDisturbancesAdapter
    private lateinit var emailEditText: EditText
    private lateinit var searchButton: Button
    private lateinit var databaseReference: DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_get_user_disturbances)

        recyclerView = findViewById(R.id.get_user_DisturbancesrecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = UserDisturbancesAdapter(ArrayList())
        recyclerView.adapter = adapter

        emailEditText = findViewById(R.id.user_email_edit_text)
        searchButton = findViewById(R.id.retrieve_disturbances_button)

        databaseReference = FirebaseDatabase.getInstance().reference

        searchButton.setOnClickListener {
            val userEmail = emailEditText.text.toString().trim()
            if (userEmail.isEmpty()) {
                Toast.makeText(this, "Please enter a user email", Toast.LENGTH_SHORT).show()
            } else {
                getUserDisturbances(userEmail)
            }
        }
    }

    private fun getUserDisturbances(userEmail: String) {
        val query = FirebaseDatabase.getInstance().reference.child("users")
            .orderByChild("email")
            .equalTo(userEmail)
        query.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(dataSnapshot: DataSnapshot) {
                if (dataSnapshot.exists()) {
                    for (userSnapshot in dataSnapshot.children) {
                        val userId = userSnapshot.key
                        userId?.let {
                            // Retrieve disturbances for the user ID
                            databaseReference.child("users").child(it).child("disturbances")
                                .addListenerForSingleValueEvent(object : ValueEventListener {
                                    override fun onDataChange(snapshot: DataSnapshot) {
                                        val disturbanceList = ArrayList<Disturbance>()
                                        for (postSnapshot in snapshot.children) {
                                            val title = postSnapshot.child("title").value.toString()
                                            val description = postSnapshot.child("description").value.toString()
                                            val disturbance = Disturbance(title, description)
                                            disturbanceList.add(disturbance)
                                        }
                                        if (disturbanceList.isNotEmpty()) {
                                            adapter.setUserDisturbances(disturbanceList)
                                            adapter.notifyDataSetChanged()
                                        } else {
                                            Toast.makeText(
                                                applicationContext,
                                                "No disturbances found for this user",
                                                Toast.LENGTH_SHORT
                                            ).show()
                                        }
                                    }

                                    override fun onCancelled(databaseError: DatabaseError) {
                                        // Handle error
                                        Toast.makeText(
                                            applicationContext,
                                            "Failed to retrieve disturbances: ${databaseError.message}",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    }
                                })
                        }
                    }
                } else {
                    Toast.makeText(applicationContext, "User not found", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onCancelled(databaseError: DatabaseError) {
                // Handle error
                Toast.makeText(
                    applicationContext,
                    "Failed to retrieve user: ${databaseError.message}",
                    Toast.LENGTH_SHORT
                ).show()
            }
        })
    }
}
