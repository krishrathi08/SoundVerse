package eu.tutorials.soundverseassignment.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import eu.tutorials.soundverseassignment.components.ChatBubble
import eu.tutorials.soundverseassignment.components.ChatInputBar
import eu.tutorials.soundverseassignment.components.HomeTopBar
import eu.tutorials.soundverseassignment.ui.theme.BackgroundBlack

@Composable
fun ChatScreen(
    onNavigateToExport: () -> Unit,
    onOpenProfile: () -> Unit
) {
    Scaffold(
        topBar = {
            HomeTopBar(
                onOpenDrawer = onOpenProfile,
                onNotificationClick = onNavigateToExport
            )
        },
        bottomBar = {
            ChatInputBar()
        },
        containerColor = BackgroundBlack
    ) { innerPadding ->
        // This is the scrollable list of messages
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(bottom = 16.dp) // Extra spacing above input bar
        ) {
            item {
                Spacer(modifier = Modifier.height(20.dp))
                ChatBubble(
                    message = "Hello there! I'm Soundverse Assistant, your music AI co-pilot. Let's get started with your project."
                )
            }
            item {
                ChatBubble(
                    message = "You can write a prompt in the text box below. Try mentioning instruments, scene, story, genre, scale etc to generate an audio clip."
                )
            }
            item {
                ChatBubble(
                    message = "For e.g. you can write 'Compose a hauntingly beautiful piano solo that captures the essence of melancholy...'",
                    showTryNowButton = true
                )
            }
        }
    }
}