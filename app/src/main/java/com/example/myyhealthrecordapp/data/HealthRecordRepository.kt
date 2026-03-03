package com.example.myyhealthrecordapp.data

import androidx.compose.runtime.mutableStateListOf

object HealthRecordRepository {
    private val _records = mutableStateListOf(
        HealthRecord(1, "Blood Pressure Check", "2024-01-15", "Vital Signs", "BP: 120/80 mmHg"),
        HealthRecord(2, "Blood Sugar Test", "2024-01-20", "Lab Result", "Glucose: 95 mg/dL"),
        HealthRecord(3, "Annual Checkup", "2024-02-01", "General", "All results normal"),
        HealthRecord(4, "Cholesterol Panel", "2024-02-10", "Lab Result", "Total: 185 mg/dL"),
        HealthRecord(5, "Heart Rate Monitor", "2024-02-20", "Vital Signs", "HR: 72 bpm")
    )

    fun getRecords(): List<HealthRecord> = _records

    fun addRecord(record: HealthRecord) {
        _records.add(record)
    }
}
