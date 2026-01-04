package com.example.p_mental.admin.get_user_disturbances.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.p_mental.R
import com.example.p_mental.disturbances.model.Disturbance

class UserDisturbancesAdapter(private var userDisturbances: List<Disturbance>) :
    RecyclerView.Adapter<UserDisturbancesAdapter.DisturbanceViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DisturbanceViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.disturbancesitem, parent, false)
        return DisturbanceViewHolder(view)
    }

    override fun onBindViewHolder(holder: DisturbanceViewHolder, position: Int) {
        val disturbance = userDisturbances[position]
        holder.bind(disturbance)
    }

    override fun getItemCount(): Int {
        return userDisturbances.size
    }

    fun setUserDisturbances(disturbances: List<Disturbance>) {
        userDisturbances = disturbances
        notifyDataSetChanged()
    }

    inner class DisturbanceViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val disturbanceTitleTextView: TextView = itemView.findViewById(R.id.disturbanceNameTextView)
        private val disturbanceDescriptionTextView: TextView = itemView.findViewById(R.id.disturbanceDescriptionTextView)

        fun bind(disturbance: Disturbance) {
            disturbanceTitleTextView.text = disturbance.disturbancetitle
            disturbanceDescriptionTextView.text = disturbance.disturbancedescription
        }
    }
}