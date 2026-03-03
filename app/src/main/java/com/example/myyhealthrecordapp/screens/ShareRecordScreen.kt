package com.example.myyhealthrecordapp.screens

import android.content.Intent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.myyhealthrecordapp.data.HealthRecord
import com.example.myyhealthrecordapp.data.HealthRecordRepository

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShareRecordScreen(navController: NavController) {
    val records = HealthRecordRepository.getRecords()
    var selectedRecord by remember { mutableStateOf<HealthRecord?>(null) }
    var shareSuccess by remember { mutableStateOf(false) }
    
    val context = LocalContext.current
    val clipboardManager = LocalClipboardManager.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Share Record") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Select a Record to Share", fontWeight = FontWeight.Bold, fontSize = 18.sp)
            
            Card(
                modifier = Modifier.fillMaxWidth().height(150.dp),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                LazyColumn(modifier = Modifier.padding(8.dp)) {
                    items(records) { record ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { selectedRecord = record }
                                .padding(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = selectedRecord == record,
                                onClick = { selectedRecord = record }
                            )
                            Column {
                                Text(record.title, fontWeight = FontWeight.SemiBold)
                                Text("${record.type} - ${record.date}", fontSize = 12.sp, color = Color.Gray)
                            }
                        }
                    }
                }
            }

            if (selectedRecord != null) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Selected: ${selectedRecord!!.title}", fontWeight = FontWeight.Bold)
                        Text(selectedRecord!!.description, fontSize = 14.sp)
                    }
                }

                Text("Share via", fontWeight = FontWeight.Bold, fontSize = 18.sp)

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    ShareOptionButton(
                        icon = Icons.Default.Email, 
                        label = "Email", 
                        modifier = Modifier.weight(1f),
                        onClick = {
                            val intent = Intent(Intent.ACTION_SEND).apply {
                                type = "text/plain"
                                putExtra(Intent.EXTRA_SUBJECT, "Health Record: ${selectedRecord!!.title}")
                                putExtra(Intent.EXTRA_TEXT, "Title: ${selectedRecord!!.title}\nType: ${selectedRecord!!.type}\nDate: ${selectedRecord!!.date}\nDescription: ${selectedRecord!!.description}")
                            }
                            context.startActivity(Intent.createChooser(intent, "Share via Email"))
                        }
                    )
                    ShareOptionButton(
                        icon = Icons.Default.Message, 
                        label = "SMS", 
                        modifier = Modifier.weight(1f),
                        onClick = {
                            val intent = Intent(Intent.ACTION_VIEW).apply {
                                data = android.net.Uri.parse("sms:")
                                putExtra("sms_body", "Health Record: ${selectedRecord!!.title}\n${selectedRecord!!.description}")
                            }
                            context.startActivity(intent)
                        }
                    )
                    ShareOptionButton(
                        icon = Icons.Default.Link, 
                        label = "Copy Link", 
                        modifier = Modifier.weight(1f),
                        onClick = {
                            val shareText = "Health Record: ${selectedRecord!!.title}\nDetails: ${selectedRecord!!.description}"
                            clipboardManager.setText(AnnotatedString(shareText))
                            shareSuccess = true
                        }
                    )
                }
            }

            if (shareSuccess) {
                Card(colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9))) {
                    Text(
                        text = "✓ Info copied to clipboard!",
                        modifier = Modifier.padding(12.dp),
                        color = Color(0xFF388E3C)
                    )
                }
            }
        }
    }
}

@Composable
fun ShareOptionButton(icon: ImageVector, label: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Card(
        modifier = modifier.clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(icon, contentDescription = label, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(28.dp))
            Spacer(modifier = Modifier.height(4.dp))
            Text(label, fontSize = 12.sp)
        }
    }
}
