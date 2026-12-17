package sa.edu.iau.cshj.studyplanner.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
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
    val doneTasks: Int = 0
)

@Composable
fun PlannerHomeScreen(
    uiState: PlannerUiState,
    onMarkDoneClick: () -> Unit,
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
    }
}

@Composable
fun PlannerHomeRoute() {
    var uiState by remember {
        mutableStateOf(PlannerUiState(greeting = "Hello, Heba!", totalTasks = 7, doneTasks = 3))
    }
    PlannerHomeScreen(
        uiState = uiState,
        onMarkDoneClick = { uiState = uiState.copy(doneTasks = uiState.doneTasks + 1) }
    )
}

@Preview(showBackground = true, name = "Nothing done yet")
@Composable
private fun PlannerHomeNothingDonePreview() {
    StudyPlannerTheme {
        PlannerHomeScreen(PlannerUiState("Hello, Heba!", 7, 0), onMarkDoneClick = {})
    }
}

@Preview(showBackground = true, name = "Everything done")
@Composable
private fun PlannerHomeEverythingDonePreview() {
    StudyPlannerTheme {
        PlannerHomeScreen(PlannerUiState("Hello, Heba!", 7, 7), onMarkDoneClick = {})
    }
}
