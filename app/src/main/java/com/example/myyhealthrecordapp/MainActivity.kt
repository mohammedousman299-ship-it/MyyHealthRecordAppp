package com.example.myyhealthrecordapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.rememberNavController
import com.example.myyhealthrecordapp.data.SettingsManager
import com.example.myyhealthrecordapp.navigation.AppNavigation
import com.example.myyhealthrecordapp.ui.theme.MyyHealthRecordAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Initialize SettingsManager to load user preferences
        SettingsManager.init(this)

        setContent {
            MyyHealthRecordAppTheme {
                val navController = rememberNavController()
                AppNavigation(navController = navController)
            }
        }
    }
}
