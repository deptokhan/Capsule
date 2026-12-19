package com.capsule.app

import android.accessibilityservice.AccessibilityService
import android.graphics.Color
import android.graphics.PixelFormat
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.view.WindowManager
import android.view.accessibility.AccessibilityEvent
import android.widget.TextView

class CapsuleService : AccessibilityService() {
    private var wm: WindowManager? = null
    private var view: View? = null

    override fun onServiceConnected() {
        super.onServiceConnected()
        showCapsule()
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {}

    override fun onInterrupt() {}

    private fun showCapsule() {
        removeCapsule()
        val text = getSharedPreferences("p", MODE_PRIVATE).getString("text", "Hello")
        val tv = TextView(this).apply {
            this.text = text
            setTextColor(Color.WHITE)
            textSize = 16f
            gravity = Gravity.CENTER
            setPadding(72, 36, 72, 36)
            background = GradientDrawable().apply {
                cornerRadius = 200f
                setColor(0x55FFFFFF)
                setStroke(3, 0x88FFFFFF.toInt())
            }
        }
        val lp = WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.TYPE_ACCESSIBILITY_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
                WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL or
                WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
            PixelFormat.TRANSLUCENT
        ).apply {
            gravity = Gravity.BOTTOM or Gravity.CENTER_HORIZONTAL
            y = 300
        }
        wm = getSystemService(WINDOW_SERVICE) as WindowManager
        wm?.addView(tv, lp)
        view = tv
    }

    private fun removeCapsule() {
        view?.let { try { wm?.removeView(it) } catch (_: Exception) {} }
        view = null
    }

    override fun onDestroy() {
        removeCapsule()
        super.onDestroy()
    }
}
