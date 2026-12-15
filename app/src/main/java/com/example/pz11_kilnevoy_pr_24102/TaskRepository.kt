package com.example.pz11_kilnevoy_pr_24102

import android.content.Context
import android.content.Intent
import android.provider.CalendarContract
import android.widget.Toast

data class Task(
    val id: Int,
    val title: String,
    val completed: Boolean = false
)

fun addTaskToCalendar(context: Context, taskTitle: String) {
    val startMillis = System.currentTimeMillis() + 60 * 60 * 1000L
    val endMillis = startMillis + 30 * 60 * 1000L

    val intent = Intent(Intent.ACTION_INSERT).apply {
        data = CalendarContract.Events.CONTENT_URI
        putExtra(CalendarContract.Events.TITLE, taskTitle)
        putExtra(CalendarContract.Events.DESCRIPTION, "Задача из приложения «Список задач»")
        putExtra(CalendarContract.EXTRA_EVENT_BEGIN_TIME, startMillis)
        putExtra(CalendarContract.EXTRA_EVENT_END_TIME, endMillis)
    }

    runCatching {
        context.startActivity(intent)
    }.onFailure {
        Toast.makeText(
            context,
            "Не удалось открыть приложение календаря",
            Toast.LENGTH_SHORT
        ).show()
    }
}