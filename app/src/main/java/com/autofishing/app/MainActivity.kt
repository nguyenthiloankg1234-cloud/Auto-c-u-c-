
package com.autofishing.app

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.provider.Settings
import android.graphics.Color
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private lateinit var statusText: TextView

    private fun dp(value: Int): Int {
        return (value * resources.displayMetrics.density).toInt()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = Color.rgb(12, 25, 20)
        window.navigationBarColor = Color.rgb(12, 25, 20)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(dp(24), dp(35), dp(24), dp(24))
            setBackgroundColor(Color.rgb(18, 30, 25))
        }

        val title = TextView(this).apply {
            text = "AUTO FISHING"
            textSize = 28f
            setTextColor(Color.rgb(100, 230, 150))
            gravity = Gravity.CENTER
        }

        val description = TextView(this).apply {
            text = "Trợ lý câu cá tự động"
            textSize = 16f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(0, dp(10), 0, dp(30))
        }

        statusText = TextView(this).apply {
            text = "Trạng thái: Chưa khởi động"
            textSize = 16f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(dp(12), dp(18), dp(12), dp(18))
        }

        val permissionButton = Button(this).apply {
            text = "CẤP QUYỀN TRỢ NĂNG"
            setOnClickListener {
                startActivity(
                    Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)
                )
            }
        }

        val startButton = Button(this).apply {
            text = "BẮT ĐẦU"
            setOnClickListener {
                statusText.text =
                    "Trạng thái: Giao diện đã sẵn sàng.\nChức năng nhận diện cá cắn câu chưa được tích hợp."
            }
        }

        val stopButton = Button(this).apply {
            text = "DỪNG"
            setOnClickListener {
                statusText.text = "Trạng thái: Đã dừng"
            }
        }

        layout.addView(
            title,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        )

        layout.addView(description)
        layout.addView(statusText)

        val buttonParams = LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            dp(55)
        ).apply {
            setMargins(0, dp(8), 0, dp(8))
        }

        layout.addView(permissionButton, buttonParams)
        layout.addView(startButton, buttonParams)
        layout.addView(stopButton, buttonParams)

        setContentView(layout)
    }
}
