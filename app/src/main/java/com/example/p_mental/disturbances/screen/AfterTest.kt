package com.example.p_mental.disturbances.screen

import android.annotation.SuppressLint
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.p_mental.R
import com.example.p_mental.analysis_test.screen.Ptest
import com.example.p_mental.disturbances.adapter.DisturbancesAdapter
import com.example.p_mental.disturbances.model.Disturbance
import com.google.firebase.database.DatabaseReference
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.*
import com.google.firebase.database.ktx.database
import com.google.firebase.ktx.Firebase

class AfterTest : AppCompatActivity() {

    lateinit var recyclerView: RecyclerView
    lateinit var adapter: DisturbancesAdapter
    var DisturbancesList = ArrayList<Disturbance>()
    private lateinit var databaseReference: DatabaseReference
    private lateinit var currentUserID: String
//    private lateinit var auth: FirebaseAuth // Firebase Authentication instance

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_after_test)

        recyclerView = findViewById(R.id.DisturbancesrecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Initialize Firebase
        val firebaseAuth = FirebaseAuth.getInstance()
        databaseReference = FirebaseDatabase.getInstance().reference.child("users")
        currentUserID = firebaseAuth.currentUser!!.uid

        // Initialize the adapter with an empty list initially
        adapter = DisturbancesAdapter(this)
        recyclerView.adapter = adapter
        val Re_analysis=findViewById<Button>(R.id.Re_analysis)


        //delete the disturbances
        Re_analysis.setOnClickListener {
            val currentUser = firebaseAuth.currentUser
            if (currentUser != null) {
                currentUser?.let { user ->
                    val database = Firebase.database
                    val userDisturbancesRef = database.getReference("users/${user.uid}/disturbances")

                    // Remove all disturbances under the user's ID
                    userDisturbancesRef.removeValue()
                        .addOnCompleteListener { task ->
                            if (task.isSuccessful) {
                                // Disturbances removed successfully
                                Toast.makeText(this, "User disturbances emptied.", Toast.LENGTH_SHORT).show()

                                // Proceed to re-analysis activity
                                val intent = Intent(this, Ptest::class.java)
                                startActivity(intent)
                            } else {
                                // Failed to remove disturbances
                                Toast.makeText(this, "Failed to empty user disturbances.", Toast.LENGTH_SHORT).show()
                            }
                        }
                }
            } else {
                // Handle the case where the current user is null
                Toast.makeText(this, "User is not logged in.", Toast.LENGTH_SHORT).show()
            }

        }

        // Retrieve user's disturbances from Firebase Database
        databaseReference.child(currentUserID).child("disturbances")
            .addListenerForSingleValueEvent(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    for (postSnapshot in snapshot.children) {
                        val title = postSnapshot.child("title").value.toString()
                        val description =
                            postSnapshot.child("description").value.toString()
                        val disturbance = Disturbance(title, description)
                        DisturbancesList.add(disturbance)
                    }
                    adapter.notifyDataSetChanged() // Notify adapter about data change
                }

                override fun onCancelled(databaseError: DatabaseError) {
                    // Handle error
                    Toast.makeText(
                        this@AfterTest,
                        "Failed to retrieve disturbances: ${databaseError.message}",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            })
    }

    // Implement the size property to return the size of DisturbancesList
    val size: Int
        get() = DisturbancesList.size

    // Implement the operator function to access DisturbancesList elements by index
    operator fun get(position: Int): Disturbance {
        return DisturbancesList[position]
    }
}