package com.example.timerapp

import android.media.MediaPlayer
import android.os.Bundle
import android.os.CountDownTimer
import android.widget.Button
import android.widget.Switch
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var timerText: TextView
    private lateinit var startButton: Button
    private lateinit var stopButton: Button
    private lateinit var resetButton: Button
    private lateinit var muteSwitch: Switch

    private var countDownTimer: CountDownTimer? = null
    private var timeLeftInMillis: Long = 60000 // 1 minute
    private var isTimerRunning = false
    private var isMuted = false

    private var mediaPlayer: MediaPlayer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        timerText = findViewById(R.id.timer_text)
        startButton = findViewById(R.id.start_button)
        stopButton = findViewById(R.id.stop_button)
        resetButton = findViewById(R.id.reset_button)
        muteSwitch = findViewById(R.id.mute_switch)

        startButton.setOnClickListener {
            if (!isTimerRunning) {
                startTimer()
                isTimerRunning = true
            }
        }

        stopButton.setOnClickListener {
            countDownTimer?.cancel()
            isTimerRunning = false
        }

        resetButton.setOnClickListener {
            countDownTimer?.cancel()
            isTimerRunning = false
            timeLeftInMillis = 60000
            updateTimerText()
        }

        muteSwitch.setOnCheckedChangeListener { _, isChecked ->
            isMuted = isChecked
        }

        updateTimerText()
    }

    private fun startTimer() {
        countDownTimer = object : CountDownTimer(timeLeftInMillis, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                timeLeftInMillis = millisUntilFinished
                updateTimerText()
            }

            override fun onFinish() {
                isTimerRunning = false
                playSound()
            }
        }.start()
    }

    private fun updateTimerText() {
        val minutes = (timeLeftInMillis / 1000) / 60
        val seconds = (timeLeftInMillis / 1000) % 60
        val timeFormatted = String.format("%02d:%02d", minutes, seconds)
        timerText.text = timeFormatted
    }

    private fun playSound() {
        if (!isMuted) {
            mediaPlayer = MediaPlayer.create(this, R.raw.alarm) // alarm.mp3 will be added in the next step
            mediaPlayer?.start()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        mediaPlayer?.release()
    }
}
