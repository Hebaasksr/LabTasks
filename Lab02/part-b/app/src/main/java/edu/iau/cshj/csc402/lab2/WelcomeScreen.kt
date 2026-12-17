package edu.iau.cshj.csc402.lab2

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import edu.iau.cshj.csc402.lab2.ui.theme.Navy
import edu.iau.cshj.csc402.lab2.ui.theme.ScreenBackground

/** Task 6: First Compose screen. */
@Composable
fun WelcomeScreen(modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().background(ScreenBackground)) {
        LabScreenHeader("CSC 402 Lab 2", "Task 6 - My First Screen")
        Card(Modifier.fillMaxWidth().padding(20.dp)) {
            Column(Modifier.fillMaxWidth().padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally) {
                Box(Modifier.size(60.dp).clip(CircleShape).background(Navy),
                    contentAlignment = Alignment.Center) {
                    Text("JU", color = Color(0xFF3DDC84), fontWeight = FontWeight.Bold, fontSize = 24.sp)
                }
                Spacer(Modifier.height(20.dp))
                Text("Hello, Jubail!", fontSize = 26.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(12.dp))
                Text("Welcome to Mobile Application\nProgramming", color = Color.Gray,
                    textAlign = TextAlign.Center)
                Spacer(Modifier.height(16.dp))
                LabChip("Built with Jetpack Compose")
            }
        }
        Text("Everything on this screen is drawn\nby ONE composable function.",
            modifier = Modifier.padding(horizontal = 24.dp), color = Color.Gray, fontSize = 13.sp)
    }
}

@Preview(showBackground = true)
@Composable
fun WelcomeScreenPreview() = WelcomeScreen()
