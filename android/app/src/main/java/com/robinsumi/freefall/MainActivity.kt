package com.robinsumi.freefall

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.speech.RecognizerIntent
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import java.util.Locale

class MainActivity : Activity() {

    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 40, 32, 40)
        }

        val title = TextView(this).apply {
            text = "FREEFALL"
            textSize = 32f
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "Your Android Voice Assistant"
            textSize = 17f
            gravity = Gravity.CENTER
        }

        status = TextView(this).apply {
            text = "Ready to assist you"
            textSize = 16f
            gravity = Gravity.CENTER
            setPadding(0, 35, 0, 35)
        }

        val speakButton = Button(this).apply {
            text = "🎙 Speak a Command"
            setOnClickListener { startVoiceInput() }
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(status)
        layout.addView(speakButton)

        setContentView(layout)
    }

    private fun startVoiceInput() {
        val intent = Intent(
            RecognizerIntent.ACTION_RECOGNIZE_SPEECH
        ).apply {
            putExtra(
                RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
            )
            putExtra(
                RecognizerIntent.EXTRA_LANGUAGE,
                Locale.getDefault()
            )
            putExtra(
                RecognizerIntent.EXTRA_PROMPT,
                "Speak your command"
            )
        }

        try {
            startActivityForResult(intent, 100)
        } catch (e: Exception) {
            Toast.makeText(
                this,
                "Speech recognition unavailable",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    @Deprecated("Legacy callback")
    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == 100 && resultCode == RESULT_OK) {
            val result = data
                ?.getStringArrayListExtra(
                    RecognizerIntent.EXTRA_RESULTS
                )?.firstOrNull()

            status.text = result ?: "No speech recognized"
        }
    }
}
