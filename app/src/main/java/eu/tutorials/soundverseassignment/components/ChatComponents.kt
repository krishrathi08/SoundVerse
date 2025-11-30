package eu.tutorials.soundverseassignment.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.soundverseassignment.components.GradientButton
import eu.tutorials.soundverseassignment.ui.theme.SurfaceGray
import eu.tutorials.soundverseassignment.ui.theme.TextGray
import eu.tutorials.soundverseassignment.ui.theme.SoundversePurple

// 1. The Top Navigation Bar
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeTopBar(
    onOpenDrawer: () -> Unit,
    onNotificationClick: () -> Unit
) {
    TopAppBar(
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "PULSE PLAYGROUND",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White
                )
                Icon(
                    imageVector = Icons.Default.KeyboardArrowDown,
                    contentDescription = null,
                    tint = TextGray,
                    modifier = Modifier.size(20.dp)
                )
            }
        },
        navigationIcon = {
            IconButton(onClick = onOpenDrawer) {
                // Using a Circle shape for the profile/menu icon background
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(CircleShape)
                        .background(SurfaceGray),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Menu, // Or Icons.Default.Person
                        contentDescription = "Profile",
                        tint = Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        },
        actions = {
            IconButton(onClick = onNotificationClick) {
                Icon(
                    imageVector = Icons.Default.Notifications,
                    contentDescription = "Notifications",
                    tint = Color.White
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.Transparent // Make it blend with background
        )
    )
}

// 2. The Chat Bubble (Matches your screenshot)
@Composable
fun ChatBubble(
    message: String,
    isAi: Boolean = true,
    showTryNowButton: Boolean = false
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp, horizontal = 16.dp),
        verticalAlignment = Alignment.Top
    ) {
        // AI Icon
        if (isAi) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF2A2A2A)), // Slightly lighter black
                contentAlignment = Alignment.Center
            ) {
                // You can replace this with an Image() later
                Icon(
                    imageVector = Icons.Rounded.AutoAwesome,
                    contentDescription = "AI",
                    tint = SoundversePurple,
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
        }

        // Message Content
        Column(modifier = Modifier.weight(1f)) {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .background(SurfaceGray)
                    .padding(16.dp)
            ) {
                Text(
                    text = message,
                    color = Color.White, // White text
                    fontSize = 14.sp,
                    lineHeight = 20.sp
                )
            }

            // The "Try Now" Gradient Button (Optional, as seen in screenshot)
            if (showTryNowButton) {
                Spacer(modifier = Modifier.height(12.dp))
                GradientButton(
                    text = "Try Now",
                    onClick = { /* TODO */ },
                    modifier = Modifier.width(120.dp) // Fixed width for the button
                )
            }
        }
    }
}

// 3. The Bottom Input Bar
@Composable
fun ChatInputBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .height(56.dp)
            .clip(RoundedCornerShape(28.dp))
            .background(SurfaceGray), // Dark gray container
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Icon: Image / Gallery
        IconButton(onClick = {}) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(SoundversePurple.copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Image, contentDescription = null, tint = SoundversePurple, modifier = Modifier.size(18.dp))
            }
        }

        // Text Field Placeholder
        Text(
            text = "What would you like to create?",
            color = TextGray,
            fontSize = 14.sp,
            modifier = Modifier.weight(1f).padding(start = 8.dp)
        )

        // Right Side Icons
        IconButton(onClick = {}) {
            Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = TextGray)
        }
        IconButton(onClick = {}) {
            Icon(Icons.Default.Add, contentDescription = null, tint = TextGray)
        }

        // Send Button
        Box(
            modifier = Modifier
                .padding(end = 4.dp)
                .size(48.dp)
                .clip(CircleShape)
                .background(SoundversePurple)
                .clickable { /* Send Action */ },
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Default.Send, contentDescription = "Send", tint = Color.White, modifier = Modifier.size(20.dp))
        }
    }
}