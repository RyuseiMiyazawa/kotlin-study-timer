data class StudySummary(
    val totalMinutes: Int,
    val averageMinutes: Double,
)

fun summarizeSessions(sessions: List<Int>): StudySummary {
    require(sessions.isNotEmpty()) { "sessions must not be empty" }
    val total = sessions.sum()
    return StudySummary(
        totalMinutes = total,
        averageMinutes = total.toDouble() / sessions.size,
    )
}

fun main(args: Array<String>) {
    if (args.isEmpty()) {
        println("usage: kotlin-study-timer <minutes> <minutes> ...")
        return
    }

    val sessions = args.map(String::toInt)
    val summary = summarizeSessions(sessions)
    println("totalMinutes=${summary.totalMinutes}")
    println("averageMinutes=${"%.2f".format(summary.averageMinutes)}")
}
