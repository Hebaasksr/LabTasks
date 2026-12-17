package edu.iau.cshj.csc402.lab2

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

/** Lab 2 navigation menu without creating another Activity. */
@Composable
fun Lab2App() {
    var screen by remember { mutableStateOf("Home") }
    BackHandler(enabled = screen != "Home") { screen = "Home" }
    Scaffold { insets ->
        Box(Modifier.fillMaxSize().padding(insets)) {
            when (screen) {
                "Home" -> LabMenuScreen(onOpen = { screen = it })
                "Task 6" -> WelcomeScreen()
                "Task 7" -> StudentIdScreen()
                "Task 8" -> AttendanceCounter()
                "Task 9" -> GreetingCard()
                "Task 10" -> CourseListScreen()
                "Task 11" -> TaskTrackerScreen()
            }
        }
    }
}

@Composable
fun LabMenuScreen(onOpen: (String) -> Unit) {
    val pages = listOf(
        "Task 6" to "First Jetpack Compose screen",
        "Task 7" to "Student ID card",
        "Task 8" to "Attendance counter",
        "Task 9" to "Greeting card",
        "Task 10" to "Course list",
        "Task 11" to "Team task tracker"
    )
    Column(Modifier.fillMaxSize()) {
        LabScreenHeader("CSC 402 Lab 2", "Lab 2 - Tasks 6 to 11")
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(pages) { (name, description) ->
                Button(onClick = { onOpen(name) }, modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.fillMaxWidth()) {
                        Text(name)
                        Text(description, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LabMenuScreenPreview() = LabMenuScreen(onOpen = {})
