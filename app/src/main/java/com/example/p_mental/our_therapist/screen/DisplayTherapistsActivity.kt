package com.example.p_mental.our_therapist.screen


import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.p_mental.R
import com.example.p_mental.our_therapist.model.Therapist
import com.example.p_mental.our_therapist.adapter.TherapistsAdapter
import com.google.firebase.database.*

class DisplayTherapistsActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: TherapistsAdapter
    private lateinit var databaseReference: DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_display_therapists)


        recyclerView = findViewById(R.id.recyclerViewTherapists)
        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = TherapistsAdapter(ArrayList()) // Initialize with empty list
        recyclerView.adapter = adapter

        databaseReference = FirebaseDatabase.getInstance().reference.child("our_therapists")

        // Retrieve therapists from Firebase Database
        databaseReference.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val therapistList = ArrayList<Therapist>()
                for (therapistSnapshot in snapshot.children) {
                    val therapist = therapistSnapshot.getValue(Therapist::class.java)
                    therapist?.let {
                        therapistList.add(it)
                    }
                }
                adapter.setTherapists(therapistList)
            }

            override fun onCancelled(databaseError: DatabaseError) {
                // Handle error
                Toast.makeText(this@DisplayTherapistsActivity, "Failed to retrieve therapists: ${databaseError.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }
}
