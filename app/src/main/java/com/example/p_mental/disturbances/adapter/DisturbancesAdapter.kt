package com.example.p_mental.disturbances.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.p_mental.R
import com.example.p_mental.disturbances.model.Disturbance
import com.example.p_mental.disturbances.screen.AfterTest

class DisturbancesAdapter(private val afterTest: AfterTest) :
    RecyclerView.Adapter<DisturbancesAdapter.DisturbanceViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DisturbanceViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.disturbancesitem, parent, false)
        return DisturbanceViewHolder(view)
    }

    override fun onBindViewHolder(holder: DisturbanceViewHolder, position: Int) {
        val disturbance = afterTest[position] // Access disturbance from AfterTest
        holder.bind(disturbance)
    }

    override fun getItemCount(): Int {
        return afterTest.size // Assuming AfterTest has a method to get size of disturbance list
    }

    inner class DisturbanceViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val disturbanceNameTextView: TextView = itemView.findViewById(R.id.disturbanceNameTextView)
        private val disturbanceDescriptionTextView: TextView = itemView.findViewById(R.id.disturbanceDescriptionTextView)

        fun bind(disturbance: Disturbance) {
            disturbanceNameTextView.text = disturbance.disturbancetitle
            disturbanceDescriptionTextView.text = disturbance.disturbancedescription
        }
    }
}