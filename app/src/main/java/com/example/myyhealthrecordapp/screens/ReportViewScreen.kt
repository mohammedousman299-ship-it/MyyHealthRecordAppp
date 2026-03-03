package com.example.myyhealthrecordapp.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.myyhealthrecordapp.data.HealthRecord
import com.example.myyhealthrecordapp.data.HealthRecordRepository
import java.util.Calendar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReportViewScreen(navController: NavController) {
    val allRecords = HealthRecordRepository.getRecords()

    // Filtering logic
    val currentMonth = Calendar.getInstance().get(Calendar.MONTH) + 1
    val currentYear = Calendar.getInstance().get(Calendar.YEAR)

    val thisMonthRecords = allRecords.filter { 
        val parts = it.date.split("-")
        if (parts.size == 3) {
            parts[0].toInt() == currentYear && parts[1].toInt() == currentMonth
        } else false
    }

    val recordTypes = listOf("Vital Signs", "Lab Result", "General", "Prescription", "Imaging")
    val statsByRecordType = recordTypes.associateWith { type ->
        allRecords.filter { it.type == type }
    }

    var selectedCategory by remember { mutableStateOf("Summary") }
    var displayedRecords by remember { mutableStateOf<List<HealthRecord>>(emptyList()) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Health Report") },
                navigationIcon = {
                    IconButton(onClick = { 
                        if (selectedCategory == "Summary") navController.popBackStack() 
                        else selectedCategory = "Summary"
                    }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { paddingValues ->
        if (selectedCategory == "Summary") {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text("Summary Overview", fontSize = 20.sp, fontWeight = FontWeight.Bold)

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    StatCard(
                        title = "Total Records", 
                        value = allRecords.size.toString(), 
                        modifier = Modifier.weight(1f),
                        onClick = { 
                            selectedCategory = "Total Records"
                            displayedRecords = allRecords
                        }
                    )
                    StatCard(
                        title = "This Month", 
                        value = thisMonthRecords.size.toString(), 
                        modifier = Modifier.weight(1f),
                        onClick = {
                            selectedCategory = "This Month"
                            displayedRecords = thisMonthRecords
                        }
                    )
                }

                Text("By Record Type", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)

                // Dynamically create grid for each record type
                statsByRecordType.entries.chunked(2).forEach { rowEntries ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        rowEntries.forEach { (type, records) ->
                            StatCard(
                                title = type, 
                                value = records.size.toString(), 
                                modifier = Modifier.weight(1f),
                                onClick = {
                                    selectedCategory = type
                                    displayedRecords = records
                                }
                            )
                        }
                        if (rowEntries.size == 1) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))
                Text("Recent Trends", fontSize = 20.sp, fontWeight = FontWeight.Bold)

                // Dynamically display recent trends
                val recentRecords = allRecords.take(4)
                if (recentRecords.isNotEmpty()) {
                    recentRecords.forEach { record ->
                        TrendItem(label = record.title, value = record.description, status = record.type, color = Color.Gray)
                    }
                } else {
                    Text("No recent records to display trends.")
                }
            }
        } else {
            // Detailed View for selected category
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(16.dp)
            ) {
                Text(
                    text = "$selectedCategory Details", 
                    fontSize = 20.sp, 
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
                
                if (displayedRecords.isEmpty()) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("No records found in this category.")
                    }
                } else {
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        contentPadding = PaddingValues(bottom = 16.dp),
                        modifier = Modifier.fillMaxSize()
                    ) {
                        items(displayedRecords) { record ->
                            RecordCard(record = record, navController = navController)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun StatCard(title: String, value: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Card(
        modifier = modifier.clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = value, fontSize = 32.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            Text(text = title, fontSize = 13.sp, color = Color.Gray)
        }
    }
}

@Composable
fun TrendItem(label: String, value: String, status: String, color: Color) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(text = label, fontWeight = FontWeight.SemiBold)
                Text(text = value, color = Color.Gray, fontSize = 13.sp)
            }
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = color.copy(alpha = 0.15f)
            ) {
                Text(
                    text = status,
                    color = color,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                )
            }
        }
    }
}
