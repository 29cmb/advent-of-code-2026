fun main() {
    fun getSortedAppearances(selector: (Pair<Int, Int>) -> Int): List<Pair<Int, Int>> {
        val lines = readInput("Day01")
        val appearances: HashMap<Int, Int> = hashMapOf()

        lines.forEach { appearances[it.toInt()] = (appearances[it.toInt()] ?: 0) + 1 }

        return appearances.toList().sortedBy(selector)
    }

    /**
     * Objective: Read from `Day01.txt` and find the 3 most common numbers in the set.
     * Once found, multiply them together.
     */
    fun partOne(): Int {
        val appearances = getSortedAppearances { -it.second }
        var answer = 1
        (0..2).forEach {
            answer *= appearances[it].first
        }

        return answer
    }

    /**
     * Objective: Opposite of part one: Get the 3 least common numbers
     * and multiply them
     */
    fun partTwo(): Int {
        val appearances = getSortedAppearances { it.second }
        var answer = 1
        (0..2).forEach {
            answer *= appearances[it].first
        }

        return answer
    }

    partOne().println()
    partTwo().println()
}
