package com.example.p_mental.sessions.booking_session.screen

import com.example.p_mental.sessions.booking_session.adapter.SessionAdapter
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.p_mental.R
import com.example.p_mental.Session
import com.google.firebase.database.*

class BookingAsession : AppCompatActivity() {
    private lateinit var sessionsRecyclerView: RecyclerView
    private lateinit var sessionsAdapter: SessionAdapter
    private lateinit var sessionsList: MutableList<Session>

    private lateinit var databaseReference: DatabaseReference
    private lateinit var childEventListener: ChildEventListener
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_booking_asession)


            sessionsList = mutableListOf()
            sessionsRecyclerView = findViewById(R.id.sessionsRecyclerView)
            sessionsList = ArrayList()
            sessionsAdapter = SessionAdapter(sessionsList)

            // Set up RecyclerView
            sessionsRecyclerView.apply {
                layoutManager = LinearLayoutManager(this@BookingAsession)
                adapter = sessionsAdapter
            }

            // Initialize Firebase Database reference and listener
            databaseReference = FirebaseDatabase.getInstance().getReference("sessions")
            childEventListener = object : ChildEventListener {
                override fun onChildAdded(snapshot: DataSnapshot, previousChildName: String?) {
                    val session = snapshot.getValue(Session::class.java)
                    session?.let {
                        sessionsList.add(session)
                        sessionsAdapter.notifyItemInserted(sessionsList.size - 1)
                    }
                }

                override fun onChildChanged(snapshot: DataSnapshot, previousChildName: String?) {
                    val updatedSession = snapshot.getValue(Session::class.java)
                    updatedSession?.let { session ->
                        val index = sessionsList.indexOfFirst { it.sessionId == session.sessionId }
                        if (index != -1) {
                            sessionsList[index] = session
                            sessionsAdapter.notifyItemChanged(index)
                        }
                    }
                }

                override fun onChildRemoved(snapshot: DataSnapshot) {
                    val removedSession = snapshot.getValue(Session::class.java)
                    removedSession?.let { session ->
                        val index = sessionsList.indexOfFirst { it.sessionId == session.sessionId }
                        if (index != -1) {
                            sessionsList.removeAt(index)
                            sessionsAdapter.notifyItemRemoved(index)
                        }
                    }
                }

                override fun onChildMoved(snapshot: DataSnapshot, previousChildName: String?) {}

                override fun onCancelled(error: DatabaseError) {}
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