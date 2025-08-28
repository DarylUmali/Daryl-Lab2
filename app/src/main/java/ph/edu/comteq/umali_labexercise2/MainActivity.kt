package ph.edu.comteq.umali_labexercise2

import android.R.attr.icon
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ph.edu.comteq.umali_labexercise2.ui.theme.Umali_labExercise2Theme

// Main activity of the app
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge() // Enables edge-to-edge drawing for modern UI

        // Sets the UI content of the activity
        setContent {
            Umali_labExercise2Theme {
                Scaffold { innerPadding ->
                    // Calls the main composable function of the app
                    BusinessCardApp(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

// Main UI Composable Function
@Composable
fun BusinessCardApp(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center, // Center content vertically
        horizontalAlignment = Alignment.CenterHorizontally // Center content horizontally
    ) {
        // State to detect if profile image is clicked
        var isImageClicked by remember { mutableStateOf(false) }

        // Profile Image
        Image(
            painter = painterResource(R.drawable.umali_daryl_t), // Image resource
            contentDescription = "Profile picture",
            modifier = Modifier
                .size(120.dp) // Image size
                .clip(CircleShape) // Make image circular
                .clickable { isImageClicked = !isImageClicked } // Toggle image clicked state
        )

        Spacer(modifier = Modifier.height(16.dp)) // Space between image and name

        // Name Text
        Text(
            text = "Daryl T Umali",
            fontSize = 28.sp,
            color = Color.Blue
        )

        // Job Title
        Text(
            text = "Android Developer Student",
            fontSize = 16.sp,
            color = Color.Blue
        )

        Spacer(modifier = Modifier.height(32.dp)) // Space before contact info

        // Contact Info Section
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            ContactInfo(
                icon = Icons.Default.Email,
                info = "erelynronald@gmail.com"
            )

            Spacer(modifier = Modifier.height(8.dp)) // Space between contact rows

            ContactInfo(
                icon = Icons.Default.Phone,
                info = "+63 09704826376"
            )

            Spacer(modifier = Modifier.height(32.dp)) // Space before button

            // State for Button press
            var isPressed by remember { mutableStateOf(false) }

            // Connect Button
            Button(
                onClick = { isPressed = !isPressed }, // Toggle button state
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Blue,
                    contentColor = Color.White
                )
            ) {
                // Button text changes on press
                Text(
                    text = if (isPressed) "Thanks for connecting" else "Connect with me",
                    color = Color.White
                )
            }
        }
    }
}

// Reusable Composable for Contact Info Row
@Composable
fun ContactInfo(icon: ImageVector, info: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, contentDescription = null, tint = Color.Blue) // Icon with blue tint
        Spacer(modifier = Modifier.width(8.dp)) // Space between icon and text
        Text(
            text = info,
            modifier = Modifier
                .background(color = Color(0xFF00BCD4)) // Light blue background
                .padding(horizontal = 8.dp, vertical = 4.dp), // Padding inside background
            color = Color.Black
        )
    }
}

// Preview function for design preview in Android Studio
@Preview(showBackground = true)
@Composable
fun BusinessCardAppPreview() {
    Umali_labExercise2Theme {
        BusinessCardApp()
    }
}