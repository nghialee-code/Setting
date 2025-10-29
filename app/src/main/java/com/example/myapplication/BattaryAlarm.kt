package com.example.myapplication

import android.os.Bundle
import android.util.Log
import android.widget.ImageView
import android.widget.SeekBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class BattaryAlarm : AppCompatActivity() {
    lateinit var fullBatteryAlarmSeekBar: SeekBar
    lateinit var lowBatteryAlarmSeekBar: SeekBar
    lateinit var batteryTemperatureAlarmSeekBar: SeekBar
    lateinit var volumeSeekBar: SeekBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_battary_alarm)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        seekbaronclick()
        back()
    }

    fun seekbaronclick() {
        fullBatteryAlarmSeekBar = findViewById(R.id.full_battery_alarm_seekbar)

        fullBatteryAlarmSeekBar.setOnSeekBarChangeListener(object :
            SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                Log.d("TAGG", "Progress: $progress")
                findViewById<TextView>(R.id.full_battery_alarm).text = "$progress%"
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {
            }

            override fun onStopTrackingTouch(seekBar: SeekBar?) {
            }
        })

        fullBatteryAlarmSeekBar.setProgress(10)

        lowBatteryAlarmSeekBar = findViewById(R.id.Low_battery_alarm_seekbar)

        lowBatteryAlarmSeekBar.setOnSeekBarChangeListener(object :
            SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                Log.d("TAGG", "Progress: $progress")
                findViewById<TextView>(R.id.Low_battery_alarm).text = "$progress%"
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {
            }

            override fun onStopTrackingTouch(seekBar: SeekBar?) {
            }
        })
        batteryTemperatureAlarmSeekBar =findViewById(R.id.Battery_Temperature_alarm_seekbar)

        batteryTemperatureAlarmSeekBar.setOnSeekBarChangeListener(object :
            SeekBar.OnSeekBarChangeListener {
                override fun onProgressChanged(
                    seekBar: SeekBar?,
                    progress: Int,
                    fromUser: Boolean
                ) {
                    Log.d("TAGG", "Progress: $progress")
                    findViewById<TextView>(R.id.Battery_Temperature_alarm).text = "$progress%"
                }

                override fun onStartTrackingTouch(seekBar: SeekBar?) {
                }

                override fun onStopTrackingTouch(seekBar: SeekBar?) {
                }
            })
        volumeSeekBar=findViewById(R.id.seekbar)

        volumeSeekBar.setOnSeekBarChangeListener(object :
            SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                Log.d("TAGG", "Progress: $progress")
                findViewById<TextView>(R.id.volume).text = "$progress%"
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {
            }

            override fun onStopTrackingTouch(seekBar: SeekBar?) {
            }
        })
    }
    fun back(){
        val back=findViewById<ImageView>(R.id.back)
        back.setOnClickListener {
            finish()
        }

    }
}