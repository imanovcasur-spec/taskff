package com.example.taskff

import android.content.Intent
import android.media.MediaPlayer
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var mp: MediaPlayer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etNumber = findViewById<EditText>(R.id.etNumber)
        val btnNext = findViewById<Button>(R.id.btnNext)
        val btnPlay = findViewById<Button>(R.id.btnPlay)
        val btnStop = findViewById<Button>(R.id.btnStop)
        val btnPause = findViewById<Button>(R.id.btnPause)

        btnNext.setOnClickListener {
            val intent = Intent(this, SecondActivity::class.java)
            intent.putExtra("num", etNumber.text.toString())
            startActivity(intent)
        }

        btnPlay.setOnClickListener {
            if (mp == null) mp = MediaPlayer.create(this, R.raw.music)
            mp?.start()
        }

        btnStop.setOnClickListener {
            mp?.stop()
            mp?.release()
            mp = null
        }

        btnPause.setOnClickListener {
            mp?.pause()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        mp?.release()
        mp = null
    }
}