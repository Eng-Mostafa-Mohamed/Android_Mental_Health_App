package com.example.p_mental.our_therapist.adapter

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.p_mental.our_therapist.model.Therapist
import com.example.p_mental.R

class TherapistsAdapter(private var therapists: List<Therapist>) :
    RecyclerView.Adapter<TherapistsAdapter.TherapistViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TherapistViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.therapist_item, parent, false)
        return TherapistViewHolder(view)
    }

    override fun onBindViewHolder(holder: TherapistViewHolder, position: Int) {
        val therapist = therapists[position]
        holder.bind(therapist)
    }

    override fun getItemCount(): Int {
        return therapists.size
    }

    @SuppressLint("NotifyDataSetChanged")
    fun setTherapists(therapists: List<Therapist>) {
        this.therapists = therapists
        notifyDataSetChanged()
    }

    inner class TherapistViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val textViewName: TextView = itemView.findViewById(R.id.textViewName)
        private val textViewMajor: TextView = itemView.findViewById(R.id.textViewMajor)
        private val textViewDescription: TextView = itemView.findViewById(R.id.textViewDescription)
        private val textViewEmail: TextView = itemView.findViewById(R.id.textViewemail) // New TextView for email

        fun bind(therapist: Therapist) {
            textViewName.text = therapist.name
            textViewMajor.text = therapist.major
            textViewDescription.text = therapist.description
            textViewEmail.text = therapist.email // Set therapist's email
        }
    }
}
