// Task 1 - Variables, types and string templates
fun task1() {
    val university = "Imam Abdulrahman Bin Faisal University"
    val courseCode = "CSC 402"
    val creditHours = 3
    var studentsEnrolled = 28   // the only var: students may still add or drop the course
    val isElective = false

    println("$courseCode has $studentsEnrolled students enrolled ($creditHours credit hours).")

    studentsEnrolled += 2
    println("$courseCode has $studentsEnrolled students enrolled ($creditHours credit hours).")

    println("University name length: ${university.length}")

    // courseCode = "CSC 403"   // does not compile: 'val' cannot be reassigned
}

fun main() = task1()
