package com.example.floatingmangaai

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.provider.Settings
import android.net.Uri
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.view.Gravity
import android.graphics.Color
import android.view.WindowManager
import android.graphics.PixelFormat
import android.view.View
import android.widget.Toast

class MainActivity : Activity() {

    private var floatingView: View? = null
    private var windowManager: WindowManager? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        windowManager = getSystemService(WINDOW_SERVICE) as WindowManager

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(30, 50, 30, 50)
        layout.setBackgroundColor(Color.rgb(25, 25, 35))

        val title = TextView(this)
        title.text = "📖 Floating Manga AI"
        title.textSize = 25f
        title.setTextColor(Color.WHITE)
        title.gravity = Gravity.CENTER

        val description = TextView(this)
        description.text = "เครื่องมือช่วยอ่านมังงะและแปลเป็นภาษาไทย"
        description.textSize = 16f
        description.setTextColor(Color.LTGRAY)
        description.gravity = Gravity.CENTER
        description.setPadding(0, 20, 0, 30)

        val startButton = Button(this)
        startButton.text = "เปิดปุ่มลอย"

        startButton.setOnClickListener {
            if (Settings.canDrawOverlays(this)) {
                showFloatingButton()
            } else {
                val intent = Intent(
                    Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:$packageName")
                )
                startActivity(intent)
            }
        }

        layout.addView(title)
        layout.addView(description)
        layout.addView(startButton)

        setContentView(layout)
    }

    private fun showFloatingButton() {
        if (floatingView != null) return

        val button = Button(this)
        button.text = "📖 AI"
        button.textSize = 16f
        button.setTextColor(Color.WHITE)
        button.setBackgroundColor(Color.rgb(90, 60, 180))

        button.setOnClickListener {
            Toast.makeText(
                this,
                "ปุ่ม AI พร้อมแล้ว! ขั้นต่อไปจะเพิ่มระบบอ่านมังงะ",
                Toast.LENGTH_SHORT
            ).show()
        }

        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT
        )

        params.gravity = Gravity.RIGHT or Gravity.CENTER_VERTICAL
        params.x = 20

        floatingView = button
        windowManager?.addView(button, params)
    }

    override fun onDestroy() {
        super.onDestroy()
        floatingView?.let {
            windowManager?.removeView(it)
        }
        floatingView = null
    }
}
