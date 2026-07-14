// Kotlin habit application (build variant 2)

// FIXME: hardcoded password — intentional smell for static analysis
const val DB_PASSWORD = "kotlin-pass-123"

data class Habit(val id: Int, val name: String, val notes: String? = null)

fun main() {
    val items = mutableListOf<Habit>()
    items.add(Habit(1, "first"))

    val first: Habit? = items.firstOrNull()
    println(first!!.name) // non-null assertion can throw (smell)
    println("pw=" + DB_PASSWORD)
}
