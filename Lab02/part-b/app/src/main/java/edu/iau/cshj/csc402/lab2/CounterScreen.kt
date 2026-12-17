package edu.iau.cshj.csc402.lab2

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import edu.iau.cshj.csc402.lab2.ui.theme.AndroidGreen
import edu.iau.cshj.csc402.lab2.ui.theme.ScreenBackground

/** Task 8: State, recomposition and remember. */
@Composable
fun AttendanceCounter(modifier: Modifier = Modifier) {
    var count by remember { mutableStateOf(0) }
    val message = if (count == 0) "Tap + to check a student in." else "$count of 30 students checked in."
    Column(modifier.fillMaxSize().background(ScreenBackground),
        horizontalAlignment = Alignment.CenterHorizontally) {
        LabScreenHeader("Attendance Counter", "Task 8 - Compose State")
        Spacer(Modifier.height(38.dp))
        Text("STUDENTS PRESENT", color = Color.Gray, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(16.dp))
        Card(Modifier.width(220.dp)) {
            Box(Modifier.fillMaxWidth().padding(vertical = 22.dp), contentAlignment = Alignment.Center) {
                Text("$count", fontSize = 52.sp, fontWeight = FontWeight.Bold)
            }
        }
        Spacer(Modifier.height(22.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Button(onClick = { if (count > 0) count-- }, enabled = count > 0,
                colors = ButtonDefaults.buttonColors(containerColor = Color.DarkGray)) {
                Text("−", fontSize = 22.sp)
            }
            Button(onClick = { count++ }, colors = ButtonDefaults.buttonColors(containerColor = AndroidGreen)) {
                Text("+", color = Color.Black, fontSize = 22.sp)
            }
        }
        Spacer(Modifier.height(12.dp))
        OutlinedButton(onClick = { count = 0 }, enabled = count > 0) { Text("Reset") }
        Spacer(Modifier.height(18.dp))
        Text(message, color = Color.Gray)
    }
}

@Preview(showBackground = true)
@Composable
fun AttendanceCounterPreview() = AttendanceCounter()
