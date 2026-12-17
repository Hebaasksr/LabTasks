package sa.edu.iau.cshj.studyplanner.ui

import android.content.Intent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import sa.edu.iau.cshj.studyplanner.model.sampleTasks
import sa.edu.iau.cshj.studyplanner.ui.theme.StudyPlannerTheme

data class TaskDetailUiState(
    val title: String = "",
    val course: String = ""
)

@Composable
fun TaskDetailScreen(
    uiState: TaskDetailUiState,
    onShareClick: () -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(uiState.title, style = MaterialTheme.typography.headlineMedium)
        Text(uiState.course, style = MaterialTheme.typography.bodyLarge)
        Button(onClick = onShareClick) { Text("Share") }
        OutlinedButton(onClick = onBackClick) { Text("Back") }
    }
}

// The Intent is built here, in the Route, and only when Share is tapped.
@Composable
fun TaskDetailRoute(taskId: Int, onBackClick: () -> Unit) {
    val context = LocalContext.current
    val task = sampleTasks.first { it.id == taskId }

    TaskDetailScreen(
        uiState = TaskDetailUiState(title = task.title, course = task.course),
        onShareClick = {
            val send = Intent(Intent.ACTION_SEND).apply {
                putExtra(Intent.EXTRA_TEXT, "Today I'm studying: ${task.title}")
                type = "text/plain"
            }
            context.startActivity(Intent.createChooser(send, "Share via"))
        },
        onBackClick = onBackClick
    )
}

@Preview(showBackground = true, name = "Detail - lab report")
@Composable
private fun TaskDetailReportPreview() {
    StudyPlannerTheme {
        TaskDetailScreen(TaskDetailUiState("Lab 7 report", "CSC 402"), onShareClick = {}, onBackClick = {})
    }
}

@Preview(showBackground = true, name = "Detail - quiz")
@Composable
private fun TaskDetailQuizPreview() {
    StudyPlannerTheme {
        TaskDetailScreen(TaskDetailUiState("Prepare for the quiz", "CSC 311"), onShareClick = {}, onBackClick = {})
    }
}
