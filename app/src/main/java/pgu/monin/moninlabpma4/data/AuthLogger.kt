package pgu.monin.moninlabpma4.data

import android.content.Context
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object AuthLogger {
    private const val FILE_NAME = "auth_logs.txt"

    fun log(context: Context, message: String) {
        val timestamp = SimpleDateFormat("dd.MM.yyyy HH:mm:ss", Locale.getDefault()).format(Date())
        val logEntry = "[$timestamp] $message\n"

        try {
            val file = File(context.filesDir, FILE_NAME)
            file.appendText(logEntry)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun readLogs(context: Context): String {
        return try {
            val file = File(context.filesDir, FILE_NAME)
            if (file.exists()) {
                file.readText()
            } else {
                "Файл логов пока пуст."
            }
        } catch (e: Exception) {
            "Ошибка чтения логов: ${e.message}"
        }
    }
}