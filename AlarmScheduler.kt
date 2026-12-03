package com.bk.tasknova

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build

object AlarmScheduler {
    fun pending(context: Context, id: String): PendingIntent {
        val intent = Intent(context, AlarmReceiver::class.java).apply {
            putExtra("alarm_id", id)
        }
        return PendingIntent.getBroadcast(context, id.hashCode(), intent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
    }

    fun schedule(context: Context, id: String, title: String, atMillis: Long, tone: String) {
        if (atMillis <= System.currentTimeMillis()) return
        val pi = pending(context, id)
        val am = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, atMillis, pi)
            else am.setExact(AlarmManager.RTC_WAKEUP, atMillis, pi)
            val prefs = context.getSharedPreferences("tasknova_alarms", Context.MODE_PRIVATE)
            prefs.edit().putString(id, "$title|$atMillis|$tone").apply()
        } catch (_: SecurityException) { }
    }

    fun cancel(context: Context, id: String) {
        val am = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        am.cancel(pending(context, id))
        context.getSharedPreferences("tasknova_alarms", Context.MODE_PRIVATE).edit().remove(id).apply()
    }

    fun restore(context: Context) {
        val prefs = context.getSharedPreferences("tasknova_alarms", Context.MODE_PRIVATE)
        prefs.all.forEach { (id, value) ->
            val parts = (value as? String)?.split("|") ?: return@forEach
            if (parts.size >= 3) {
                val time = parts[1].toLongOrNull() ?: return@forEach
                if (time > System.currentTimeMillis()) schedule(context, id, parts[0], time, parts[2])
                else prefs.edit().remove(id).apply()
            }
        }
    }
}
