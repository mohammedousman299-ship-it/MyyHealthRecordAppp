package com.example.myyhealthrecordapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.myyhealthrecordapp.screens.*

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object SignUp : Screen("signup")
    object RecordsList : Screen("records_list")
    object AddRecord : Screen("add_record")
    object ReportView : Screen("report_view")
    object ShareRecord : Screen("share_record")
    object Settings : Screen("settings")
    object ChangePassword : Screen("change_password")
}

@Composable
fun AppNavigation(navController: NavHostController) {
    NavHost(navController = navController, startDestination = Screen.RecordsList.route) {
        composable(Screen.Login.route) {
            LoginScreen(navController)
        }
        composable(Screen.SignUp.route) {
            SignUpScreen(navController)
        }
        composable(Screen.RecordsList.route) {
            RecordsListScreen(navController)
        }
        composable(Screen.AddRecord.route) {
            AddRecordScreen(navController)
        }
        composable(Screen.ReportView.route) {
            ReportViewScreen(navController)
        }
        composable(Screen.ShareRecord.route) {
            ShareRecordScreen(navController)
        }
        composable(Screen.Settings.route) {
            SettingsScreen(navController)
        }
        composable(Screen.ChangePassword.route) {
            ChangePasswordScreen(navController)
        }
    }
}