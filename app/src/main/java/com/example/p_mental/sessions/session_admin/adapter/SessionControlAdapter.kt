package com.example.p_mental.sessions.session_admin.adapter


import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.p_mental.R
import com.example.p_mental.Session
import com.google.firebase.database.*

class SessionControlAdapter(private val sessionList: MutableList<Session>) :
    RecyclerView.Adapter<SessionControlAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_session_control, parent, false)
        return ViewHolder(view)
    }
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val session = sessionList[position]
        holder.bind(session)
    }

    override fun getItemCount(): Int {
        return sessionList.size
    }

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val doctorNameTextView: TextView = itemView.findViewById(R.id.doctorName)
        private val dateTextView: TextView = itemView.findViewById(R.id.date)
        private val timeTextView: TextView = itemView.findViewById(R.id.time)
        private val bookedbyemailTextView: TextView = itemView.findViewById(R.id.bookedby)
        private val isbookedlTextView: TextView = itemView.findViewById(R.id.isbooked)
        private val deleteButton: Button = itemView.findViewById(R.id.deleteButton)

        fun bind(session: Session) {
            doctorNameTextView.text = session.doctorName
            dateTextView.text = session.session_date
            timeTextView.text = session.session_time

            // Get reference to the Firebase database
            val databaseReference = FirebaseDatabase.getInstance().getReference("sessions")
            // Query to get the booked by email for this session
            databaseReference.child(session.sessionId).addListenerForSingleValueEvent(object : ValueEventListener {
                override fun onDataChange(dataSnapshot: DataSnapshot) {
                    val bookedByEmail = dataSnapshot.child("bookedByEmail").getValue(String::class.java)
                    bookedbyemailTextView.text = bookedByEmail ?: "Not booked yet"
                }

                override fun onCancelled(databaseError: DatabaseError) {
                    // Handle errors
                }
            })

            // Hide the delete button if the session is booked
            deleteButton.visibility = if (session.isBooked) View.GONE else View.VISIBLE
            isbookedlTextView.visibility = if (session.isBooked) View.VISIBLE  else View.GONE
            deleteButton.setOnClickListener {
                val sessionToDelete = sessionList[adapterPosition]

                // Get reference to the Firebase database
                val databaseReference = FirebaseDatabase.getInstance().getReference("sessions")

                // Query to find the session to delete
                val query = databaseReference.orderByChild("sessionId").equalTo(sessionToDelete.sessionId)

                // Execute the query
                query.addListenerForSingleValueEvent(object : ValueEventListener {
                    override fun onDataChange(dataSnapshot: DataSnapshot) {
                        // Loop through the results and remove the session from the database
                        for (snapshot in dataSnapshot.children) {
                            snapshot.ref.removeValue()
                        }
                    }

                    override fun onCancelled(databaseError: DatabaseError) {
                        // Handle errors
                    }
                })

                // Remove the session from the list and notify the adapter
                sessionList.removeAt(adapterPosition)
                notifyItemRemoved(adapterPosition)
            }
        }
    }}