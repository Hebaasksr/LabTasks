package edu.iau.cshj.csc402.lab3

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import edu.iau.cshj.csc402.lab3.ui.theme.CSC402Lab3Theme

data class Student(
    val name: String,
    val program: String,
    val gpa: String,
    val email: String,
    val city: String
)

val sampleStudent = Student(
    name = "Ahmed Al-Qahtani",
    program = "Computer Science - Level 4",
    gpa = "4.62",
    email = "2200001234@iau.edu.sa",
    city = "Jubail, Eastern Province"
)

/** Tasks 1, 2, 5 and 6: one student, drawn only with theme colour roles and type styles. */
@Composable
fun StudentCard(
    student: Student,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                StudentAvatar(name = student.name)
                Spacer(Modifier.width(12.dp))
                // weight(1f) takes all the leftover width and pushes the GPA to the right edge.
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = student.name,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = student.program,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Text(
                    text = student.gpa,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            HorizontalDivider()
            Text(
                text = student.email,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = student.city,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

/** Task 3: in a Box the first child is at the back, so the status dot must come second. */
@Composable
fun StudentAvatar(
    name: String,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier) {
        Box(
            modifier = Modifier
                .size(52.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.primary),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = initialsOf(name),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onPrimary
            )
        }
        // tertiary, not primary: the dot must stand out from the primary-coloured avatar behind it.
        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .size(16.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.tertiary)
                .border(2.dp, MaterialTheme.colorScheme.surface, CircleShape)
        )
    }
}

/** "Ahmed Al-Qahtani" -> "AQ": the prefix "Al-" is skipped, as in the handout's figure. */
private fun initialsOf(name: String): String =
    name.split(" ")
        .map { it.removePrefix("Al-") }
        .filter { it.isNotBlank() }
        .take(2)
        .joinToString("") { it.first().uppercase() }

@Preview(name = "Light", showBackground = true)
@Preview(
    name = "Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
private fun StudentCardPreview() {
    CSC402Lab3Theme {
        StudentCard(student = sampleStudent)
    }
}

@Preview(name = "Long name", showBackground = true)
@Composable
private fun StudentCardLongNamePreview() {
    CSC402Lab3Theme {
        StudentCard(student = sampleStudent.copy(name = "Abdulrahman Al-Mutairi"))
    }
}

@Preview(name = "Font scale 1.5", showBackground = true, fontScale = 1.5f)
@Composable
private fun StudentCardLargeFontPreview() {
    CSC402Lab3Theme {
        StudentCard(student = sampleStudent)
    }
}
