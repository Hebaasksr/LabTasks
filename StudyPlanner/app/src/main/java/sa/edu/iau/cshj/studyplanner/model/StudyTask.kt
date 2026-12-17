package sa.edu.iau.cshj.studyplanner.model

data class StudyTask(
    val id: Int,
    val title: String,
    val course: String,
    val isDone: Boolean = false
)

// The starting list. Titles and courses never change, so the detail screen can look a task up by id.
val sampleTasks = listOf(
    StudyTask(1, "Lab 7 report", "CSC 402", isDone = true),
    StudyTask(2, "Review Compose state", "CSC 402"),
    StudyTask(3, "Prepare for the quiz", "CSC 311"),
    StudyTask(4, "Solve chapter 4 problems", "CSC 231"),
    StudyTask(5, "Read the next lecture", "CSC 402"),
    StudyTask(6, "Draw the ER diagram", "CSC 311")
)
