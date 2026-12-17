package edu.iau.cshj.csc402.lab2

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import edu.iau.cshj.csc402.lab2.ui.theme.Navy
import edu.iau.cshj.csc402.lab2.ui.theme.ScreenBackground

/** Task 7: Student ID card. */
@Composable
fun StudentIdScreen(modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().background(ScreenBackground)) {
        LabScreenHeader("Student ID Card", "Task 7 - Row and Column")
        Card(Modifier.fillMaxWidth().padding(18.dp)) {
            Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(64.dp).clip(CircleShape).background(Navy), contentAlignment = Alignment.Center) {
                    Text("HA", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                }
                Spacer(Modifier.width(14.dp))
                Column {
                    Text("Heba Askar", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                    Text("Computer Science", color = Color.Gray)
                    Text("2240006064", fontFamily = FontFamily.Monospace, fontSize = 12.sp)
                    Spacer(Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        LabChip("Level 4")
                        LabChip("CSHJ", green = false)
                    }
                }
            }
        }
        HorizontalDivider(Modifier.padding(horizontal = 18.dp))
        Card(Modifier.fillMaxWidth().padding(18.dp)) {
            Row(Modifier.fillMaxWidth().padding(vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceEvenly) {
                StatItem("4.42", "GPA")
                StatItem("78", "Credits")
                StatItem("Active", "Status")
            }
        }
    }
}

/** Reusable stat item; Task 7 requires this to be extracted. */
@Composable
fun StatItem(value: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Text(label, fontSize = 12.sp, color = Color.Gray)
    }
}

@Preview(showBackground = true)
@Composable
fun StudentIdScreenPreview() = StudentIdScreen()
