package iot.iot_project

import android.content.Context
import java.io.File
import java.time.LocalTime

private const val OPTIONS_FILE = "dropdown_options.txt"

/** "12:00 AM", "01:00 AM", ... "11:00 PM" */
fun generateTimeOptions(): List<String> =
    listOf("AM", "PM").flatMap { period ->
        (0..11).map { hour -> "%02d:00 %s".format(if (hour == 0) 12 else hour, period) }
    }

fun readDaytimeHours(context: Context): Pair<String, String> {
    val file = File(context.filesDir, OPTIONS_FILE)
    val lines = if (file.exists()) file.readLines() else emptyList()
    val default = generateTimeOptions().first()
    return Pair(lines.getOrElse(0) { default }, lines.getOrElse(1) { default })
}

fun saveDaytimeHours(context: Context, start: String, end: String) {
    File(context.filesDir, OPTIONS_FILE).writeText("$start\n$end")
}

fun isInRange(start: String, end: String, now: LocalTime = LocalTime.now()): Boolean =
    now.isAfter(parseTime(start)) && now.isBefore(parseTime(end))

private fun parseTime(text: String): LocalTime {
    val hour = text.substring(0, 2).toInt() % 12
    val minute = text.substring(3, 5).toInt()
    return LocalTime.of(if (text.endsWith("PM")) hour + 12 else hour, minute)
}
