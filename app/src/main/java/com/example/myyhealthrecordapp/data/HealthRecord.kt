package com.example.myyhealthrecordapp.data

data class HealthRecord(
    val id: Int,
    val title: String,
    val date: String,
    val type: String,
    val description: String,
    val doctorName: String? = null,
    val notes: String? = null,
    val patientName: String? = null
)
