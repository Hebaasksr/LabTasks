// Task 4 - Null safety
fun describeTeam(teamName: String?): String =
    teamName?.let { "Team: $it (${it.length} characters)" } ?: "Team not registered yet"

fun task4() {
    val nickname: String? = null
    val fullName: String = "Abdullah Al-Qahtani"
    println(fullName.length)
    println(nickname?.length) // Prints null because nickname is null (safe call).
    println(nickname ?: "no nickname set")
    println(describeTeam("Team Falcon"))
    println(describeTeam(null))
    // println(nickname!!)   // throws NullPointerException at runtime
}
fun main() = task4()
