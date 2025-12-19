package com.example.wearostimer

import android.app.Activity
import android.os.Bundle
import android.os.CountDownTimer
import com.example.wearostimer.databinding.ActivityMainBinding

class MainActivity : Activity() {

    private lateinit var binding: ActivityMainBinding
    private var timer: CountDownTimer? = null
    private var isRunning = false
    private var timeRemainingMillis: Long = 60000 // 1 minute default

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        updateTimerText()

        binding.buttonStart.setOnClickListener {
            if (isRunning) {
                pauseTimer()
            } else {
                startTimer()
            }
        }

        binding.buttonReset.setOnClickListener {
            resetTimer()
        }
    }

    private fun startTimer() {
        timer = object : CountDownTimer(timeRemainingMillis, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                timeRemainingMillis = millisUntilFinished
                updateTimerText()
            }

            override fun onFinish() {
                isRunning = false
                timeRemainingMillis = 0
                updateTimerText()
                binding.buttonStart.text = "Start"
            }
        }.start()

        isRunning = true
        binding.buttonStart.text = "Pause"
    }

    private fun pauseTimer() {
        timer?.cancel()
        isRunning = false
        binding.buttonStart.text = "Start"
    }

    private fun resetTimer() {
        timer?.cancel()
        isRunning = false
        timeRemainingMillis = 60000 // Reset to 1 minute
        updateTimerText()
        binding.buttonStart.text = "Start"
    }

    private fun updateTimerText() {
        val minutes = (timeRemainingMillis / 1000) / 60
        val seconds = (timeRemainingMillis / 1000) % 60
        binding.textTimer.text = String.format("%02d:%02d", minutes, seconds)
    }
}
