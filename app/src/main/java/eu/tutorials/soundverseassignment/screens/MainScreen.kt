package eu.tutorials.soundverseassignment.screens

import android.Manifest
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import eu.tutorials.soundverseassignment.components.SideMenuContent
import eu.tutorials.soundverseassignment.utils.NotificationHelper
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun MainScreen(
    onNavigateToExport: () -> Unit
) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val context = LocalContext.current

    // State to control the Foreground Alert Dialog
    var showAlertDialog by remember { mutableStateOf(false) }

    // Permission Launcher (for Android 13+)
    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
        onResult = { /* Permission granted/denied logic */ }
    )

    // Function to Simulate "Incoming Notification" logic
    fun triggerDemoNotification() {
        scope.launch {
            // 1. Close drawer so we can see what happens
            drawerState.close()

            // 2. Wait 5 seconds (Time to close app if testing background)
            delay(5000)

            showAlertDialog = true // Shows dialog if app is open
            NotificationHelper.showSystemNotification(context) // Shows tray icon
        }
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                drawerContainerColor = Color.Transparent,
                drawerContentColor = Color.White
            ) {
                // Pass our trigger function to the side menu
                SideMenuContent(
                    paddingValues = NavigationDrawerItemDefaults.ItemPadding,
                    onTestNotificationClick = {
                        // Ask permission first (Android 13+)
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                            permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                        }
                        triggerDemoNotification()
                    }
                )
            }
        },
        gesturesEnabled = true
    ) {
        ChatScreen(
            onNavigateToExport = onNavigateToExport,
            onOpenProfile = { scope.launch { drawerState.open() } }
        )

        // THE FOREGROUND ALERT DIALOG
        if (showAlertDialog) {
            AlertDialog(
                onDismissRequest = { showAlertDialog = false },
                title = { Text("New Notification") },
                text = { Text("Your music generation is ready! Do you want to view it?") },
                confirmButton = {
                    TextButton(onClick = {
                        showAlertDialog = false
                        onNavigateToExport() // Navigate to Export Screen
                    }) {
                        Text("View")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showAlertDialog = false }) {
                        Text("Dismiss")
                    }
                }
            )
        }
    }
}