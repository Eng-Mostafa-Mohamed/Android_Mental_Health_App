package com.example.p_mental.sessions.usersessions.adapter
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.p_mental.R
import com.example.p_mental.Session
import com.google.firebase.database.FirebaseDatabase

class MySessionAdapter(private var sessionList: List<Session>) :
    RecyclerView.Adapter<MySessionAdapter.SessionViewHolder>() {

    inner class SessionViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val doctorNameTextView: TextView = itemView.findViewById(R.id.doctorNameTextView)
        val sessionDateTextView: TextView = itemView.findViewById(R.id.sessionDateTextView)
        val sessionTimeTextView: TextView = itemView.findViewById(R.id.sessionTimeTextView)
        val cancelButton: Button = itemView.findViewById(R.id.cancelButton)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SessionViewHolder {
        val itemView = LayoutInflater.from(parent.context)
            .inflate(R.layout.mysession_item, parent, false)
        return SessionViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: SessionViewHolder, position: Int) {
        val currentSession = sessionList[position]
        holder.doctorNameTextView.text = currentSession.doctorName
        holder.sessionDateTextView.text = currentSession.session_date
        holder.sessionTimeTextView.text = currentSession.session_time

        // Handle cancel button click
        holder.cancelButton.setOnClickListener {
            cancelSession(currentSession)
            currentSession.BookedByEmail=""
            currentSession.isBooked=false

        }
    }

    override fun getItemCount(): Int {
        return sessionList.size
    }

    fun setData(newList: List<Session>) {
        sessionList = newList
        notifyDataSetChanged()
    }
    private fun cancelSession(session: Session) {
        // Get reference to the session in the database
        val sessionRef = FirebaseDatabase.getInstance().getReference("sessions").child(session.sessionId)
          session.isBooked=false
          session.BookedByEmail=""
        // Update session status to available and bookedByEmail to ""
        sessionRef.child("booked").setValue(false)
        sessionRef.child("bookedByEmail").setValue("")

        // Optionally, you can remove the session from the local list
        sessionList = sessionList.filter { it.sessionId != session.sessionId }
         notifyDataSetChanged()
    }
}
