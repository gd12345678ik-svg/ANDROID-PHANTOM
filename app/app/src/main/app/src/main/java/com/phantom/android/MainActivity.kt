
package com.phantom.android

import android.Manifest
import android.app.Activity
import android.content.pm.PackageManager
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.graphics.Color
import android.util.TypedValue

class MainActivity : Activity() {

    private lateinit var root: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showWelcome()
    }

    private fun showWelcome() {
        root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
            setBackgroundColor(Color.BLACK)
        }

        val title = TextView(this).apply {
            text = "ANDROID PHANTOM"
            setTextColor(Color.RED)
            setTextSize(TypedValue.COMPLEX_UNIT_SP, 28f)
            gravity = Gravity.CENTER
        }

        val warning = TextView(this).apply {
            text = "HORROR GAME\n\nLoud sounds and flashing lights.\nA live front camera preview will appear at the end."
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            textSize = 16f
        }

        val cameraButton = Button(this).apply {
            text = "START CAMERA DEMO"
            setOnClickListener {
                if (checkSelfPermission(Manifest.permission.CAMERA)
                    == PackageManager.PERMISSION_GRANTED) {
                    showCameraMessage()
                } else {
                    requestPermissions(
                        arrayOf(Manifest.permission.CAMERA), 100
                    )
                }
            }
        }

        root.addView(title)
        root.addView(warning)
        root.addView(cameraButton)
        setContentView(root)
    }

    private fun showCameraMessage() {
        root.removeAllViews()

        val message = TextView(this).apply {
            text = "ПОСМОТРИ НА СЕБЯ"
            setTextColor(Color.RED)
            setTextSize(TypedValue.COMPLEX_UNIT_SP, 28f)
            gravity = Gravity.CENTER
        }

        root.addView(message)
        root.postDelayed({ showWelcome() }, 10000)
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(
            requestCode, permissions, grantResults
        )
        if (requestCode == 100 &&
            grantResults.isNotEmpty() &&
            grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            showCameraMessage()
        }
    }
}
