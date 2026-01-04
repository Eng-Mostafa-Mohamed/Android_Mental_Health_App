package com.example.p_mental.sessions.booking_session.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.p_mental.R
import com.example.p_mental.Session
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase


class SessionAdapter(private val sessionsList: List<Session>) :
    RecyclerView.Adapter<SessionAdapter.ViewHolder>() {
    val database = FirebaseDatabase.getInstance()
    val sessionsRef = database.getReference("sessions")
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_sessions, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val session = sessionsList[position]
        holder.bind(session)
    }

    override fun getItemCount(): Int {
        return sessionsList.size
    }

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val doctorNameTextView: TextView = itemView.findViewById(R.id.doctorName)
        private val dateTextView: TextView = itemView.findViewById(R.id.date)
        private val timeTextView: TextView = itemView.findViewById(R.id.time)
        private val bookButton: Button = itemView.findViewById(R.id.bookButton)
        private val context: Context = itemView.context


        fun bind(session: Session) {
            doctorNameTextView.text = session.doctorName
            dateTextView.text = session.session_date
            timeTextView.text = session.session_time

          //  val isBooked = loadSessionState(session.sessionId)

            if (session.isBooked) {
                // Session is already booked
                bookButton.text = "Booked"
                bookButton.isEnabled = false
            }
            else {
                // Session is not booked
                bookButton.text = "Book"
                bookButton.isEnabled = true

                bookButton.setOnClickListener {

                    val currentUser = FirebaseAuth.getInstance().currentUser
                    currentUser?.let { user ->
                        // Get user's display name (name) and email
                        val userEmail = user.email ?: "Unknown"


                        // Assuming session is already initialized and represents the session you want to book
                        session.isBooked = true


                    // Handle button click event to book the session
                    sessionsRef.child(session.sessionId).child("booked").setValue(true)
                    sessionsRef.child(session.sessionId).child("bookedByEmail").setValue(userEmail)
                    // Update the session as booked
                    session.isBooked = true

                    // Save session state
                    saveSessionState(session.sessionId, true)

                    // Update the UI to show the session as booked
                    bookButton.text = "Booked"
                    bookButton.isEnabled = false

                } }
            }
        }

        private fun saveSessionState(sessionId: String, isBooked: Boolean) {
            val sharedPreferences = context.getSharedPreferences("SessionState", Context.MODE_PRIVATE)
            val editor = sharedPreferences.edit()
            editor.putBoolean(sessionId, isBooked)
            editor.apply()
        }

        private fun loadSessionState(sessionId: String): Boolean {
            val sharedPreferences = context.getSharedPreferences("SessionState", Context.MODE_PRIVATE)
            // Check if session is booked in SharedPreferences
            return sharedPreferences.getBoolean(sessionId, false) // Default value is false (not booked)
        }

 }
}


