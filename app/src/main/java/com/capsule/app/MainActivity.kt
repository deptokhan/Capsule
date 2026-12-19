package com.capsule.app

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestPermissions(arrayOf(Manifest.permission.POST_NOTIFICATIONS), 1)

        val prefs = getSharedPreferences("p", MODE_PRIVATE)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 120, 48, 48)
        }
        val input = EditText(this).apply {
            setText(prefs.getString("text", "Hello"))
            hint = "ক্যাপসুলের লেখা"
        }
        val permBtn = Button(this).apply {
            text = "1. Overlay permission দাও"
            setOnClickListener {
                startActivity(
                    Intent(
                        Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                        Uri.parse("package:$packageName")
                    )
                )
            }
        }
        val startBtn = Button(this).apply {
            text = "2. ক্যাপসুল চালু করো"
            setOnClickListener {
                prefs.edit().putString("text", input.text.toString()).apply()
                if (!Settings.canDrawOverlays(this@MainActivity)) {
                    Toast.makeText(this@MainActivity, "আগে Overlay permission দাও", Toast.LENGTH_LONG).show()
                } else {
                    startForegroundService(Intent(this@MainActivity, OverlayService::class.java))
                }
            }
        }
        val stopBtn = Button(this).apply {
            text = "বন্ধ করো"
            setOnClickListener {
                stopService(Intent(this@MainActivity, OverlayService::class.java))
            }
        }
        root.addView(input)
        root.addView(permBtn)
        root.addView(startBtn)
        root.addView(stopBtn)
        setContentView(root)
    }
}
