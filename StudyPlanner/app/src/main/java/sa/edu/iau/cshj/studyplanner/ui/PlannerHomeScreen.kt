package sa.edu.iau.cshj.studyplanner.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import sa.edu.iau.cshj.studyplanner.model.StudyTask
import sa.edu.iau.cshj.studyplanner.model.sampleTasks
import sa.edu.iau.cshj.studyplanner.ui.theme.StudyPlannerTheme

data class PlannerUiState(
    val greeting: String = "",
    val tasks: List<StudyTask> = emptyList()
)

@Composable
fun PlannerHomeScreen(
    uiState: PlannerUiState,
    onTaskClick: (Int) -> Unit,
    onDoneChange: (Int, Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(uiState.greeting, style = MaterialTheme.typography.headlineMedium)
        // Progress is counted from the list, so it can never disagree with the check boxes.
        Text("${uiState.tasks.count { it.isDone }} of ${uiState.tasks.size} done")
        LazyColumn {
            items(uiState.tasks, key = { it.id }) { task ->
                TaskItem(
                    task = task,
                    onTaskClick = onTaskClick,
                    onDoneChange = onDoneChange
                )
            }
        }
    }
}

// A List<StudyTask> cannot go into a Bundle directly, so each task is saved as four simple values.
private val TaskListSaver = listSaver<List<StudyTask>, Any>(
    save = { tasks ->
        tasks.flatMap { listOf(it.id, it.title, it.course, it.isDone) }
    },
    restore = { saved ->
        saved.chunked(4).map { (id, title, course, isDone) ->
            StudyTask(id as Int, title as String, course as String, isDone as Boolean)
        }
    }
)

@Composable
fun PlannerHomeRoute(onTaskClick: (Int) -> Unit) {
    var tasks by rememberSaveable(stateSaver = TaskListSaver) { mutableStateOf(sampleTasks) }

    PlannerHomeScreen(
        uiState = PlannerUiState(greeting = "Hello, Heba!", tasks = tasks),
        onTaskClick = onTaskClick,
        onDoneChange = { id, isDone ->
            // A new list with one new task object; the old list is never edited.
            tasks = tasks.map { task ->
                if (task.id == id) task.copy(isDone = isDone) else task
            }
        }
    )
}

@Preview(showBackground = true, name = "Home with five tasks")
@Composable
private fun PlannerHomeScreenPreview() {
    StudyPlannerTheme {
        PlannerHomeScreen(
            uiState = PlannerUiState("Hello, Heba!", sampleTasks.take(5)),
            onTaskClick = {},
            onDoneChange = { _, _ -> }
        )
    }
}
