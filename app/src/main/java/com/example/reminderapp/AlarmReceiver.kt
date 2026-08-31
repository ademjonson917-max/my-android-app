package com.example.reminderapp

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.example.reminderapp.util.NotificationHelper

class AlarmReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        val id = intent?.getLongExtra("reminder_id", -1L) ?: -1L
        val title = intent?.getStringExtra("reminder_title") ?: "Reminder"
        val message = "موعد تذكير: $title"
        NotificationHelper.showNotification(context, id.toInt(), title, message)
    }
}
