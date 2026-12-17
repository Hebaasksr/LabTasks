// Task 3 - Decisions with if and when
fun letterGrade(mark: Int): String = when (mark) {
    !in 0..100 -> "Invalid"
    in 95..100 -> "A+"
    in 90..94 -> "A"
    in 85..89 -> "B+"
    in 80..84 -> "B"
    in 75..79 -> "C+"
    in 70..74 -> "C"
    in 65..69 -> "D+"
    in 60..64 -> "D"
    else -> "F"
}

fun status(mark: Int): String = if (mark in 60..100) "Pass" else "Fail"

fun task3() {
    for (mark in listOf(97, 88, 74, 61, 45, 130)) {
        println("Mark $mark -> ${letterGrade(mark)} (${status(mark)})")
    }
}
fun main() = task3()
