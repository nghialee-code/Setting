package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        actionClick()

    }

    fun actionClick(){
        findViewById<LinearLayout>(R.id.ln_EnableAnimatrion).setOnClickListener {
            Log.d("TAGG","Click Enable Animation")
        }
        findViewById<LinearLayout>(R.id.ln_favourite).setOnClickListener {
            Log.d("TAGG","Click Favourite")
            var intent = Intent(this, MainActivity6::class.java)
            startActivity(intent)
        }
        findViewById<LinearLayout>(R.id.ln_lookScreem).setOnClickListener {
            Log.d("TAGG","Click Look Screem")
            var intent = Intent(this, MainActivity5::class.java)
            startActivity(intent)
        }
        findViewById<LinearLayout>(R.id.ln_language).setOnClickListener {
            Log.d("TAGG","Click Language")
            var intent = Intent(this, MainActivity4::class.java)
            startActivity(intent)
        }
        findViewById<LinearLayout>(R.id.ln_RatingApp).setOnClickListener {
            Log.d("TAGG","Click Rating App")
            var intent = Intent(this, MainActivity3::class.java)
            startActivity(intent)
        }
        findViewById<LinearLayout>(R.id.ln_ShareApp).setOnClickListener {
            Log.d("TAGG","Click Share App")
            var intent = Intent(this, MainActivity2::class.java)
            startActivity(intent)
        }
        findViewById<LinearLayout>(R.id.ln_FeedBack).setOnClickListener {
            Log.d("TAGG","Click Feed Back")
            var intent = Intent(this, BattaryAlarm::class.java)
            startActivity(intent)
        }
        findViewById<LinearLayout>(R.id.ln_PrivacyPolicy).setOnClickListener {
            Log.d("TAGG","Click Privacy Policy")
            var intent = Intent(this, FullBatteryAlarmActivity::class.java)
            startActivity(intent)
        }
    }
}