fun main() {
    fun String.getWaypointsSegment(distance: Int) = this.substring((distance % this.length) + 1, this.length) + this

    val program = readInput("Day02")[0]
    val waypoints = "roygbv"

    /**
     * Objective: Given the sequence of waypoints that endlessly repeat, find the distance that
     * the robot will travel given a provided program. This program has a list of letters that
     * correspond to waypoints, and will navigate to the next waypoint of that letter
     *
     * Ex:
     *
     *    - A robot with program roygbv would travel a total distance of 11.
     *
     *    - A robot with program vbgyor would travel a total distance of 30.
     *
     *    - A robot with program vvvvvv would travel a total distance of 35.
     */
    fun partOne(): Int {
        var distance = 0

        program.forEach { char ->
            val waypointsSegment = waypoints.getWaypointsSegment(distance)
            waypointsSegment.indexOfFirst { it == char }.let {
                check(it != -1)
                distance += it + 1
            }
        }

        return distance
    }

    /**
     * Objective: Find a way to rewrite the provided program to maximize the distance the robot will travel
     * only by rearranging the instructions already in the file
     */
    fun partTwo(): Int {
        var distance = 0
        var remainingProgram = program

        while (!remainingProgram.isEmpty()) {
            val waypointsSegment = waypoints.getWaypointsSegment(distance)

            waypointsSegment
                .toList()
                .filter { it in remainingProgram }
                .map { it to waypointsSegment.indexOfFirst { char -> char == it } }
                .maxByOrNull { it.second }!!
                .let {
                    distance += it.second + 1
                    remainingProgram = remainingProgram.replaceFirst(it.first.toString(), "")
                }
        }

        return distance
    }

    partOne().println()
    partTwo().println()
}
