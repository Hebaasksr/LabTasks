// Task 2 - Functions, default values and named arguments
fun greetStudent(name: String, course: String = "CSC 402"): String =
    "Welcome to $course, $name!"

fun finalMark(quizzes: Double, project: Double, finalExam: Double): Double =
    quizzes * 0.10 + project * 0.70 + finalExam * 0.20

fun printBanner(title: String, width: Int = 40) {
    println("-".repeat(width))
    println(title)
    println("-".repeat(width))
}

fun task2() {
    printBanner("CSC 402 Lab 2")
    println(greetStudent("Sara"))
    println(greetStudent(name = "Omar", course = "CSC 311"))
    val positional = finalMark(80.0, 95.0, 90.0)
    val named = finalMark(finalExam = 90.0, quizzes = 80.0, project = 95.0)
    println("Positional arguments: $positional")
    println("Named arguments: $named")
}
fun main() = task2()
