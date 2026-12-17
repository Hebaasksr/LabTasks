// Task 5 - Data classes and collections
data class Course(val code: String, val title: String, val credits: Int, val days: String)

fun findCourse(list: List<Course>, code: String): String =
    list.firstOrNull { it.code == code }?.title ?: "Course not found"

fun task5() {
    val courses = listOf(
        Course("CSC 402", "Mobile Application Programming", 3, "Mon / Wed"),
        Course("CSC 311", "Database Systems", 4, "Sun / Tue"),
        Course("CSC 340", "Operating Systems", 3, "Mon / Wed"),
        Course("MATH 202", "Discrete Mathematics", 3, "Sun / Thu"),
        Course("ENG 214", "Technical Writing", 2, "Tue")
    )
    println("All courses:")
    courses.forEach { println(it) }
    println("3+ credit courses: ${courses.filter { it.credits >= 3 }}")
    println("Course codes: ${courses.map { it.code }}")
    println("Total credits: ${courses.sumOf { it.credits }}")
    println(findCourse(courses, "CSC 402"))
    println(findCourse(courses, "CSC 999"))
    val updated = courses.first { it.code == "CSC 402" }.copy(credits = 4)
    println("Copied version: $updated")
    println("Unchanged original: ${courses.first { it.code == "CSC 402" }}")
}
fun main() = task5()
