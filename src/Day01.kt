/**
 * Objective: Read from `Day01.txt` and find the 3 most common numbers in the set.
 * Once found, multiply them together.
 */
fun main() {
    val lines = readInput("Day01")
    val appearances: HashMap<Int, Int> = hashMapOf()

    lines.forEach { appearances[it.toInt()] = (appearances[it.toInt()] ?: 0) + 1 }

    val sorted = appearances.toList().sortedBy { -it.second }
    var answer = 1
    (0..2).forEach {
        answer *= sorted[it].first
    }

    println(answer)
}
