package sa.edu.iau.cshj.studyplanner.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import sa.edu.iau.cshj.studyplanner.ui.theme.StudyPlannerTheme

data class PlannerUiState(
    val greeting: String = "",
    val totalTasks: Int = 0,
    val doneTasks: Int = 0,
    val tasks: List<String> = emptyList()
)

@Composable
fun PlannerHomeScreen(
    uiState: PlannerUiState,
    onMarkDoneClick: () -> Unit,
    onTaskClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(uiState.greeting, style = MaterialTheme.typography.headlineMedium)
        Text("${uiState.doneTasks} of ${uiState.totalTasks} done")
        Button(
            onClick = onMarkDoneClick,
            enabled = uiState.doneTasks < uiState.totalTasks
        ) {
            Text("Mark one task done")
        }
        uiState.tasks.forEach { title ->
            OutlinedButton(onClick = { onTaskClick(title) }) { Text(title) }
        }
    }
}

@Composable
fun PlannerHomeRoute(onTaskClick: (String) -> Unit) {
    var uiState by remember {
        mutableStateOf(
            PlannerUiState(
                greeting = "Hello, Heba!",
                totalTasks = 4,
                doneTasks = 1,
                tasks = listOf(
                    "Lab 5 report",
                    "Review Compose state",
                    "Prepare for the quiz",
                    "Read Lecture 5"
                )
            )
        )
    }
    PlannerHomeScreen(
        uiState = uiState,
        onMarkDoneClick = { uiState = uiState.copy(doneTasks = uiState.doneTasks + 1) },
        onTaskClick = onTaskClick
    )
}

@Preview(showBackground = true, name = "Nothing done yet")
@Composable
private fun PlannerHomeNothingDonePreview() {
    StudyPlannerTheme {
        PlannerHomeScreen(
            PlannerUiState("Hello, Heba!", 2, 0, listOf("Lab 5 report", "Read Lecture 5")),
            onMarkDoneClick = {},
            onTaskClick = {}
        )
    }
}

@Preview(showBackground = true, name = "Everything done")
@Composable
private fun PlannerHomeEverythingDonePreview() {
    StudyPlannerTheme {
        PlannerHomeScreen(
            PlannerUiState("Hello, Heba!", 2, 2, listOf("Lab 5 report", "Read Lecture 5")),
            onMarkDoneClick = {},
            onTaskClick = {}
        )
    }
}
