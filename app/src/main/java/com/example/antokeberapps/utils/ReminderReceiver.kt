package com.example.antokeberapps.utils

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.example.antokeberapps.home.pertemuan_3.ThirdResultActivity

class ReminderReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {

        val title = intent.getStringExtra("title") ?: "Pengingat"
        val message = intent.getStringExtra("message") ?: "Waktunya melakukan sesuatu"

        val targetIntent = Intent(context, ThirdResultActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }

        NotificationHelper.showNotification(
            context,
            title,
            message,
            targetIntent
        )
    }
}