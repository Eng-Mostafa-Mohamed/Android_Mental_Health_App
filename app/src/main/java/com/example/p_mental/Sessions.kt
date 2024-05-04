package com.example.p_mental

data class Session(


    val sessionId: String = "",
    val session_date: String = "",
    val session_time: String = "",
    val doctorName: String = "",
    var isBooked: Boolean =false,
    var BookedByEmail: String = ""

) {

    constructor() : this("", "", "", "",
        false,"")
}
