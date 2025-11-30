package eu.tutorials.soundverseassignment

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import eu.tutorials.soundverseassignment.ui.theme.SoundVerseAssignmentTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.runtime.LaunchedEffect
import eu.tutorials.soundverseassignment.screens.ChatScreen
import eu.tutorials.soundverseassignment.screens.MainScreen
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import eu.tutorials.soundverseassignment.screens.ExportScreen
import eu.tutorials.soundverseassignment.screens.MainScreen

class MainActivity : ComponentActivity() {
    private fun createNotificationChannel() {
        eu.tutorials.soundverseassignment.utils.NotificationHelper.createNotificationChannel(this)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        createNotificationChannel()

        setContent {
            SoundVerseAssignmentTheme {
                // 1. Create the NavController
                val navController = rememberNavController()

                LaunchedEffect(Unit) {
                    if (intent?.getStringExtra("navigate_to") == "export") {
                        navController.navigate("export")
                    }
                }

                NavHost(navController = navController, startDestination = "home") {

                    // Route 1: Home (Chat + Side Menu)
                    composable("home") {
                        MainScreen(
                            onNavigateToExport = { navController.navigate("export") }
                        )
                    }

                    // Route 2: Export Screen
                    composable("export") {
                        ExportScreen(
                            onBack = { navController.popBackStack() },
                            onDone = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }
}