package com.example.p_mental.analysis_test.adapter

import android.content.Context
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.p_mental.analysis_test.model.Question
import com.example.p_mental.R

class QuestionAdapter(private val context: Context, private val questionList: MutableList<Question>) :
    RecyclerView.Adapter<QuestionAdapter.QuestionViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): QuestionViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item, parent, false)
        return QuestionViewHolder(view)
    }

    override fun onBindViewHolder(holder: QuestionViewHolder, position: Int) {
        questionList.forEach { Log.d("TEstlog", "onBindViewHolder: ${it.selectedOption}")}
        val question = questionList[position]
        holder.questionTextView.text = question.questionText
        holder.option1RadioButton.text = question.option1
        holder.option2RadioButton.text = question.option2

        // Set checked state of radio buttons based on selectedOption
        holder.option1RadioButton.isChecked = question.selectedOption == question.option1
        holder.option2RadioButton.isChecked = question.selectedOption == question.option2
//        if (question)
//        holder.optionRadioGroup.check()
//        // Set up radio button listeners to update selectedOption
//
//        //deal with radio group insteed of dealing with each single radio button
//        holder.optionRadioGroup.setOnCheckedChangeListener { radioGroup, i ->
//            if (i == R.id.option1RadioButton) {
//                questionList[position].selectedOption = question.option1
//            } else if (i == R.id.option2RadioButton) {
//                questionList[position].selectedOption = question.option2
//
//            }
//        }


         holder.option1RadioButton.setOnCheckedChangeListener(null) // Remove previous listener to avoid conflicts
         holder.option1RadioButton.setOnCheckedChangeListener { _, isChecked ->
             if (isChecked) {
                 question.selectedOption = question.option1
             }
         }

         holder.option2RadioButton.setOnCheckedChangeListener(null) // Remove previous listener to avoid conflicts
         holder.option2RadioButton.setOnCheckedChangeListener { _, isChecked ->
             if (isChecked) {
                 question.selectedOption = question.option2
             }
         }
    }

    override fun getItemCount(): Int {
        return questionList.size
    }

    inner class QuestionViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val questionTextView: TextView = itemView.findViewById(R.id.questionTextView)
        val optionRadioGroup: RadioGroup = itemView.findViewById(R.id.radioGroup)
        val option1RadioButton: RadioButton = itemView.findViewById(R.id.option1RadioButton)
        val option2RadioButton: RadioButton = itemView.findViewById(R.id.option2RadioButton)
    }
}