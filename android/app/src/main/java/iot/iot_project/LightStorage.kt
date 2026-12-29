package iot.iot_project

import android.content.Context
import android.net.Uri
import android.widget.Toast
import com.google.firebase.storage.FirebaseStorage
import java.io.File
import java.io.IOException
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

private const val COMMAND_FILE = "active.txt"
private const val USAGE_FILE = "bulbOnTime.txt"

/** Adds "On" or "Off" to the command file. The Raspberry Pi reads its last line. */
fun sendLightCommand(context: Context, turnOn: Boolean) {
    appendAndUpload(context, COMMAND_FILE, if (turnOn) "On" else "Off")
}

/** Adds one usage record. The website reads this file. */
fun logUsage(context: Context, seconds: Long) {
    val now = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))
    appendAndUpload(context, USAGE_FILE, "$now - Time On: $seconds seconds")
}

private fun appendAndUpload(context: Context, name: String, line: String) {
    try {
        val file = File(context.getExternalFilesDir(null), name)
        file.appendText(line + "\n")
        FirebaseStorage.getInstance().reference.child(name)
            .putFile(Uri.fromFile(file))
            .addOnFailureListener {
                Toast.makeText(context, "Could not upload to Firebase Storage", Toast.LENGTH_SHORT).show()
            }
    } catch (e: IOException) {
        Toast.makeText(context, "Error writing to file", Toast.LENGTH_SHORT).show()
    }
}
