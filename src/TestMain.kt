fun main() {
    val summary = summarizeSessions(listOf(25, 30, 45))
    check(summary.totalMinutes == 100)
    check(summary.averageMinutes == 100.0 / 3.0)
    println("OK")
}
