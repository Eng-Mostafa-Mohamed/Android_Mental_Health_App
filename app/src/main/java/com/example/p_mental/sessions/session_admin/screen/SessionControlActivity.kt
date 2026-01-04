package com.example.p_mental.sessions.session_admin.screen

import android.annotation.SuppressLint
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.p_mental.R
import com.example.p_mental.Session
import com.example.p_mental.sessions.session_admin.adapter.SessionControlAdapter
import com.google.firebase.database.*

class SessionControlActivity : AppCompatActivity() {
    private lateinit var sessionRecyclerView: RecyclerView
    private lateinit var sessionAdapter: SessionControlAdapter
    private lateinit var sessionList: MutableList<Session>
    private lateinit var databaseReference: DatabaseReference
    private lateinit var childEventListener: ChildEventListener

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_session_control)


        sessionList = mutableListOf()
        sessionRecyclerView = findViewById(R.id.sessionRecyclerView)
        sessionAdapter = SessionControlAdapter(sessionList)

        sessionRecyclerView.apply {
            layoutManager = LinearLayoutManager(this@SessionControlActivity)
            adapter = sessionAdapter
        }

        // Initialize Firebase Database reference and listener
        databaseReference = FirebaseDatabase.getInstance().getReference("sessions")
        childEventListener = object : ChildEventListener {
            override fun onChildAdded(snapshot: DataSnapshot, previousChildName: String?) {
                val session = snapshot.getValue(Session::class.java)
                session?.let {
                    sessionList.add(session)
                    sessionAdapter.notifyItemInserted(sessionList.size - 1)
                }
            }

            override fun onChildChanged(snapshot: DataSnapshot, previousChildName: String?) {
                val updatedSession = snapshot.getValue(Session::class.java)
                updatedSession?.let { session ->
                    val index = sessionList.indexOfFirst { it.sessionId == session.sessionId }
                    if (index != -1) {
                        sessionList[index] = session
                        sessionAdapter.notifyItemChanged(index)
                    }
                }
            }

            override fun onChildRemoved(snapshot: DataSnapshot) {
                val removedSession = snapshot.getValue(Session::class.java)
                removedSession?.let { session ->
                    val index = sessionList.indexOfFirst { it.sessionId == session.sessionId }
                    if (index != -1) {
                        sessionList.removeAt(index)
                        sessionAdapter.notifyItemRemoved(index)
                    }
                }
            }

            override fun onChildMoved(snapshot: DataSnapshot, previousChildName: String?) {}

            override fun onCancelled(error: DatabaseError) {
                Log.e("SessionControlActivity", "Database error: ${error.message}")
                Toast.makeText(this@SessionControlActivity, "Failed to retrieve sessions.", Toast.LENGTH_SHORT).show()
            }
        }

        // Start listening for session updates
        databaseReference.addChildEventListener(childEventListener)
    }

    override fun onDestroy() {
        super.onDestroy()
        // Stop listening for session updates
        databaseReference.removeEventListener(childEventListener)
    }
}