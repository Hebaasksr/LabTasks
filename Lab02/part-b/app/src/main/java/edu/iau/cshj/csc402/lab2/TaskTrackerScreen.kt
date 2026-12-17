package edu.iau.cshj.csc402.lab2

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import edu.iau.cshj.csc402.lab2.ui.theme.AndroidGreen
import edu.iau.cshj.csc402.lab2.ui.theme.Navy
import edu.iau.cshj.csc402.lab2.ui.theme.ScreenBackground

data class TeamTask(val id: Int, val title: String, val owner: String, val isDone: Boolean = false)

/** Task 11: List owns state. TaskRow only receives task and onToggle event. */
@Composable
fun TaskTrackerScreen(modifier: Modifier = Modifier) {
    val tasks = remember {
        mutableStateListOf(
            TeamTask(1, "Create GitHub repository", "Fatimah", true),
            TeamTask(2, "Write project proposal", "Omar", true),
            TeamTask(3, "Design the login screen", "Noura"),
            TeamTask(4, "Set up Android Studio", "Yousef")
        )
    }
    val done = tasks.count { it.isDone }
    val open = tasks.size - done
    Column(modifier.fillMaxSize().background(ScreenBackground)) {
        LabScreenHeader("Team Task Tracker", "Task 11 - Challenge")
        Row(
            Modifier.fillMaxWidth().padding(16.dp).background(Navy).padding(18.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            SummaryStat("$done", "Done")
            SummaryStat("$open", "Open")
            SummaryStat("${tasks.size}", "Total")
        }
        LazyColumn(Modifier.weight(1f),
            contentPadding = PaddingValues(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(tasks, key = { it.id }) { task ->
                TaskRow(task = task, onToggle = {
                    val index = tasks.indexOfFirst { it.id == task.id }
                    if (index >= 0) tasks[index] = tasks[index].copy(isDone = !tasks[index].isDone)
                })
            }
        }
        Button(onClick = {
            val nextId = (tasks.maxOfOrNull { it.id } ?: 0) + 1
            tasks.add(TeamTask(nextId, "New task", "Heba Askar"))
        }, modifier = Modifier.fillMaxWidth().padding(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = AndroidGreen, contentColor = Color.Black)) {
            Text("+  Add task", fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun SummaryStat(value: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, color = AndroidGreen, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Text(label, color = Color.LightGray, fontSize = 12.sp)
    }
}

@Composable
fun TaskRow(task: TeamTask, onToggle: () -> Unit) {
    Card(Modifier.fillMaxWidth()) {
        Row(Modifier.fillMaxWidth().padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = task.isDone, onCheckedChange = { onToggle() })
            Column(Modifier.weight(1f)) {
                Text(task.title, fontWeight = FontWeight.Bold,
                    color = if (task.isDone) Color.Gray else Color.Black,
                    textDecoration = if (task.isDone) TextDecoration.LineThrough else TextDecoration.None)
                Text(task.owner, fontSize = 12.sp, color = Color.Gray)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TaskTrackerScreenPreview() = TaskTrackerScreen()
