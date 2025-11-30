package eu.tutorials.soundverseassignment.screens

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.soundverseassignment.components.GradientButton
import eu.tutorials.soundverseassignment.ui.theme.BackgroundBlack
import eu.tutorials.soundverseassignment.ui.theme.SoundversePurple
import eu.tutorials.soundverseassignment.ui.theme.SurfaceGray
import eu.tutorials.soundverseassignment.ui.theme.TextGray

@Composable
fun ExportScreen(
    onBack: () -> Unit,
    onDone: () -> Unit
) {
    val context = LocalContext.current

    Scaffold(
        containerColor = BackgroundBlack,
        topBar = {
            // Simple Back Button
            Row(modifier = Modifier.padding(16.dp)) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = Color.White,
                    modifier = Modifier.clickable { onBack() }
                )
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // 1. Title Section
            Text(
                text = "Ready to share",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Text(
                text = "Saved to device and your library",
                fontSize = 14.sp,
                color = TextGray,
                modifier = Modifier.padding(top = 8.dp)
            )

            Spacer(modifier = Modifier.height(32.dp))

            // 2. Video Placeholder (The central card)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp) // Approximate height from screenshot
                    .clip(RoundedCornerShape(16.dp))
                    .background(SurfaceGray),
                contentAlignment = Alignment.Center
            ) {
                // Placeholder content
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Default.Share, // Generic icon for video
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(48.dp)
                    )
                    Text("Video Preview", color = TextGray)
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // 3. Share Buttons
            GradientButton(
                text = "Share to Instagram Stories",
                onClick = { shareToInstagramStory(context) },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            // TikTok Button (Solid Purple)
            Button(
                onClick = { /* TikTok Logic */ },
                colors = ButtonDefaults.buttonColors(containerColor = SoundversePurple),
                shape = RoundedCornerShape(50),
                modifier = Modifier.fillMaxWidth().height(50.dp)
            ) {
                Text("Share to TikTok", fontWeight = FontWeight.Bold, color = Color.White)
            }

            Spacer(modifier = Modifier.height(24.dp))

            // 4. Social Row (Instagram, Whatsapp, etc.)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                SocialIconItem(color = Color(0xFFE1306C), label = "Insta") // Pink
                SocialIconItem(color = Color(0xFF25D366), label = "WA")    // Green
                SocialIconItem(color = Color(0xFF1877F2), label = "FB")    // Blue
                SocialIconItem(color = Color.Gray, label = "Other")
            }

            Spacer(modifier = Modifier.weight(1f)) // Push Done button to bottom

            // 5. Done Button
            Button(
                onClick = onDone,
                colors = ButtonDefaults.buttonColors(containerColor = SurfaceGray),
                shape = RoundedCornerShape(50),
                modifier = Modifier
                    .width(150.dp)
                    .padding(bottom = 32.dp)
            ) {
                Text("Done", color = Color.White)
            }
        }
    }
}

@Composable
fun SocialIconItem(color: Color, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(color),
            contentAlignment = Alignment.Center
        ) {
            // Just using the first letter as a placeholder icon
            Text(text = label.take(1), color = Color.White, fontWeight = FontWeight.Bold)
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(text = label, color = TextGray, fontSize = 10.sp)
    }
}

// Helper function for Instagram Intent
fun shareToInstagramStory(context: Context) {
    // 1. Create the Intent
    val intent = Intent("com.instagram.share.ADD_TO_STORY")

    // 2. Attach a dummy image/video URI (You would use a FileProvider in a real app)
    // For this assignment, we just try to launch the intent to show we know how.
    // intent.setDataAndType(uri, "image/*") 

    // 3. Grant permissions flag
    intent.flags = Intent.FLAG_GRANT_READ_URI_PERMISSION

    // 4. Check if Instagram is installed
    if (context.packageManager.resolveActivity(intent, 0) != null) {
        context.startActivity(intent)
    } else {
        Toast.makeText(context, "Instagram not installed on this device", Toast.LENGTH_SHORT).show()
    }
}