package com.example.p_mental.sessions.usersessions.screen
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.p_mental.R
import com.example.p_mental.Session
import com.example.p_mental.sessions.usersessions.adapter.MySessionAdapter
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.database.*
import com.google.firebase.ktx.Firebase

class MySessionsActivity : AppCompatActivity() {

    private lateinit var sessionRecyclerView: RecyclerView
    private lateinit var sessionList: MutableList<Session>
    private lateinit var adapter: MySessionAdapter
    private lateinit var auth: FirebaseAuth
    private lateinit var databaseReference: DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_my_sessions)

        // Initialize Firebase Authentication
        auth = Firebase.auth

        // Initialize RecyclerView and adapter
        sessionList = mutableListOf()
        adapter = MySessionAdapter(sessionList)
        sessionRecyclerView = findViewById(R.id.mysessionRecyclerView)
        sessionRecyclerView.adapter = adapter
        sessionRecyclerView.layoutManager = LinearLayoutManager(this)

        // Initialize Firebase Database reference
        databaseReference = FirebaseDatabase.getInstance().getReference("sessions")

        // Load the user's sessions
        loadUserSessions()
    }

    private fun loadUserSessions() {
        // Get the current user's ID
        val userId = auth.currentUser?.uid

        // Check if user is logged in
        if (userId != null) {
            // Query to get the sessions booked by the current user
            val query = databaseReference.orderByChild("bookedByEmail").equalTo(auth.currentUser?.email)

            // Add listener to retrieve data
            query.addListenerForSingleValueEvent(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    sessionList.clear()
                    for (sessionSnapshot in snapshot.children) {
                        val session = sessionSnapshot.getValue(Session::class.java)
                        session?.let {
                            sessionList.add(it)
                        }
                    }
                    adapter.setData(sessionList)
                }

                override fun onCancelled(error: DatabaseError) {
                    // Handle error
                    Toast.makeText(this@MySessionsActivity, "Failed to load sessions.", Toast.LENGTH_SHORT).show()
                }
            })
        } else {
            // User is not logged in
            // Handle accordingly (e.g., redirect to login screen)
        }
    }

}
