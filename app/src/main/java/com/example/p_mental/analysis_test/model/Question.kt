package com.example.p_mental.analysis_test.model

data class Question(
    val questionText: String,
    val option1: String,
    val option2: String,
    var selectedOption: String? = null
)