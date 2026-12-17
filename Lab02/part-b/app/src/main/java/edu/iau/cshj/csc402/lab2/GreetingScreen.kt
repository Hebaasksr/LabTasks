package edu.iau.cshj.csc402.lab2

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import edu.iau.cshj.csc402.lab2.ui.theme.ScreenBackground

/** Task 9: Text input and reactive greeting. */
@Composable
fun GreetingCard(modifier: Modifier = Modifier) {
    var name by remember { mutableStateOf("") }
    var submittedName by remember { mutableStateOf("") }
    Column(modifier.fillMaxSize().background(ScreenBackground)) {
        LabScreenHeader("Greeting Card", "Task 9 - Text Input")
        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            OutlinedTextField(value = name, onValueChange = { name = it },
                label = { Text("Your name") }, singleLine = true, modifier = Modifier.fillMaxWidth())
            Button(onClick = { submittedName = name.trim() },
                enabled = name.isNotBlank(), modifier = Modifier.fillMaxWidth()) {
                Text("Show greeting")
            }
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    if (submittedName.isEmpty()) {
                        Text("Your greeting will appear here.")
                    } else {
                        Text("Marhaba, $submittedName!", fontSize = 22.sp, fontWeight = FontWeight.Bold)
                        Text("Your name has ${submittedName.length} letters.")
                        LabChip("CSC 402 - Lab 2")
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingCardPreview() = GreetingCard()
