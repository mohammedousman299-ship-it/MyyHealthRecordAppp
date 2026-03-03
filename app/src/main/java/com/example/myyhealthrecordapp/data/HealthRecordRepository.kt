package com.example.myyhealthrecordapp.data

import androidx.compose.runtime.mutableStateListOf

object HealthRecordRepository {
    private val _records = mutableStateListOf<HealthRecord>()

    fun getRecords(): List<HealthRecord> = _records

    fun addRecord(record: HealthRecord) {
        _records.add(0, record) // Add to top of list
    }
}
