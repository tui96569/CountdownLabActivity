package edu.temple.countdownlabactivity

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val TAG = "MAIN"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val input = findViewById<EditText>(R.id.secondsInput)
        val button = findViewById<Button>(R.id.button)

        button.setOnClickListener {
            val text = input.text?.toString()?.trim()
            val seconds = text?.toIntOrNull()

            if (seconds == null || seconds < 0) {
                Log.d(TAG, "Invalid seconds: $text")
                input.error = "Enter a non-negative integer"
                return@setOnClickListener
            }

            val intent = Intent(this, CountdownService::class.java)
                .putExtra(CountdownService.EXTRA_SECONDS, seconds)
                startService(intent)
        }
    }
}