package eu.tutorials.soundverseassignment.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import eu.tutorials.soundverseassignment.ui.theme.BackgroundBlack
import eu.tutorials.soundverseassignment.ui.theme.SoundversePurple

@Composable
fun SideMenuContent(
    paddingValues: PaddingValues,
    onTestNotificationClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundBlack) // Dark background for the menu
            .padding(top = paddingValues.calculateTopPadding())
            .padding(16.dp)
    ) {
        // Profile Section
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .clip(CircleShape)
                    .background(SoundversePurple),
                contentAlignment = Alignment.Center
            ) {
                Text("SV", color = Color.White, fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text("Soundverse User", color = Color.White, fontWeight = FontWeight.Bold)
                Text("user@soundverse.ai", color = Color.Gray, fontSize = 12.sp)
            }
        }

        Spacer(modifier = Modifier.height(32.dp))
        HorizontalDivider(color = Color.DarkGray)
        Spacer(modifier = Modifier.height(32.dp))

        // Menu Items
        DrawerItem(icon = Icons.Default.Person, label = "Profile")
        DrawerItem(icon = Icons.Default.Settings, label = "Settings")
        Spacer(modifier = Modifier.height(24.dp))
        Button(
            onClick = onTestNotificationClick,
            colors = ButtonDefaults.buttonColors(containerColor = SoundversePurple)
        ) {
            Text("Test Notification (Wait 5s)")
        }
        Spacer(modifier = Modifier.weight(1f))
        DrawerItem(icon = Icons.Default.Logout, label = "Log Out")
    }
}

@Composable
fun DrawerItem(icon: ImageVector, label: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = Color.LightGray)
        Spacer(modifier = Modifier.width(16.dp))
        Text(label, color = Color.White, fontSize = 16.sp)
    }
}