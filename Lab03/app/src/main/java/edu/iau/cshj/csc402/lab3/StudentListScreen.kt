package edu.iau.cshj.csc402.lab3

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import edu.iau.cshj.csc402.lab3.ui.theme.CSC402Lab3Theme

// Invented sample students, used only to fill the list.
val sampleStudents = listOf(
    sampleStudent,
    Student("Abdulrahman Al-Mutairi", "Computer Science · Level 6", "4.10", "2200001235@iau.edu.sa", "Dammam, Eastern Province"),
    Student("Sara Al-Harbi", "Computer Science · Level 4", "4.85", "2200001236@iau.edu.sa", "Khobar, Eastern Province"),
    Student("Noura Al-Dosari", "Computer Science · Level 8", "3.97", "2200001237@iau.edu.sa", "Jubail, Eastern Province"),
    Student("Omar Al-Zahrani", "Computer Science · Level 2", "4.33", "2200001238@iau.edu.sa", "Qatif, Eastern Province"),
    Student("Layla Al-Shehri", "Computer Science · Level 6", "4.51", "2200001239@iau.edu.sa", "Dhahran, Eastern Province")
)

/** Task 10: the same StudentCard, unchanged, repeated in a LazyColumn. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudentListScreen(
    students: List<Student>,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(title = { Text("CSC 402") })
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item { StudentListHeader(title = "Students", count = students.size) }
            items(students) { student ->
                StudentCard(student = student)
            }
        }
    }
}

@Composable
private fun StudentListHeader(
    title: String,
    count: Int,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onBackground
        )
        Text(
            text = "$count students",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Preview(name = "Light", showBackground = true)
@Preview(name = "Dark", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun StudentListScreenPreview() {
    CSC402Lab3Theme {
        StudentListScreen(students = sampleStudents)
    }
}
