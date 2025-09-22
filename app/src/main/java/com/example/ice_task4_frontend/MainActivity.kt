package com.example.ice_task4_frontend

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.content.ClipData
import android.content.ClipboardManager
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.messaging.FirebaseMessaging

class MainActivity : AppCompatActivity() {
    lateinit var tokenView: TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        tokenView = findViewById(R.id.tokenText)
        val copyBtn = findViewById<Button>(R.id.copyBtn)

        FirebaseMessaging.getInstance().token.addOnCompleteListener { task ->
            if (!task.isSuccessful) {
                tokenView.text = "Failed to get token: " + task.exception?.message
                return@addOnCompleteListener
            }
            val token = task.result
            tokenView.text = token
        }

        copyBtn.setOnClickListener {
            val clipboard = getSystemService(CLIPBOARD_SERVICE) as ClipboardManager
            clipboard.setPrimaryClip(ClipData.newPlainText("FCM Token", tokenView.text))
        }
    }
}