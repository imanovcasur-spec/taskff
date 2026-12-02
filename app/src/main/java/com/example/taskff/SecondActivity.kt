package com.example.taskff

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        val tvNumber = findViewById<TextView>(R.id.tvNumber)
        val btnCall = findViewById<Button>(R.id.btnCall)

        val number = intent.getStringExtra("num")
        if (!number.isNullOrEmpty()) {
            tvNumber.text = number
        }

        btnCall.setOnClickListener {
            val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:${tvNumber.text}"))
            startActivity(intent)
        }
    }
}