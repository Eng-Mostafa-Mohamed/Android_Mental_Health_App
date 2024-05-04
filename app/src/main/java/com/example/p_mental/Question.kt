package com.example.p_mental

data class Question(
    val questionText: String,
    val option1: String,
    val option2: String,
    var selectedOption: String? = null
)