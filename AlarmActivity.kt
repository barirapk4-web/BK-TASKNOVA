package com.bk.tasknova

import android.app.Activity
import android.os.Bundle
import android.media.Ringtone
import android.media.RingtoneManager
import android.view.Gravity
import android.view.WindowManager
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class AlarmActivity : Activity() {
    private var ringtone: Ringtone? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (android.os.Build.VERSION.SDK_INT >= 27) {
            setShowWhenLocked(true); setTurnScreenOn(true)
        } else {
            window.addFlags(WindowManager.LayoutParams.FLAG_SHOW_WHEN_LOCKED or WindowManager.LayoutParams.FLAG_TURN_SCREEN_ON or WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        }
        val title = intent.getStringExtra("title") ?: "Your reminder"
        val id = intent.getStringExtra("alarm_id") ?: ""
        val layout = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; gravity = Gravity.CENTER; setPadding(32,32,32,32); setBackgroundColor(0xFF11152B.toInt()) }
        layout.addView(TextView(this).apply { text = "BK TASKNOVA"; textSize = 22f; setTextColor(0xFFB9A7FF.toInt()) })
        layout.addView(TextView(this).apply { text = title; textSize = 28f; gravity = Gravity.CENTER; setTextColor(-1); setPadding(0,30,0,30) })
        layout.addView(Button(this).apply { text = "Dismiss"; setOnClickListener { stopAlarm(); AlarmScheduler.cancel(this@AlarmActivity, id); finish() } })
        layout.addView(Button(this).apply { text = "Snooze 5 minutes"; setOnClickListener { stopAlarm(); AlarmScheduler.schedule(this@AlarmActivity, id, title, System.currentTimeMillis()+5*60*1000, "chime"); finish() } })
        setContentView(layout)
        try {
            ringtone = RingtoneManager.getRingtone(this, RingtoneManager.getDefaultUri(RingtoneManager.TYPE_ALARM))
            ringtone?.play()
        } catch (_: Exception) {}
    }
    private fun stopAlarm() { try { ringtone?.stop() } catch (_: Exception) {} }
    override fun onDestroy() { stopAlarm(); super.onDestroy() }
}
