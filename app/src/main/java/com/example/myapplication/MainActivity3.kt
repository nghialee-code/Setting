package com.example.myapplication

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity3 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main3)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        DrawableResource()
        ketThuc()
    }

    fun DrawableResource() {
        val view = findViewById<View>(R.id.ln_two)
        val view2 = findViewById<View>(R.id.ln_three)
        val view3 = findViewById<View>(R.id.ln_four)
        view.setOnClickListener {
            view.setBackgroundResource(R.drawable.phong_vien)
            view2.setBackgroundResource(R.drawable.phong)
            view3.setBackgroundResource(R.drawable.phong)
        }
        view2.setOnClickListener {
            view2.setBackgroundResource(R.drawable.phong_vien)
            view.setBackgroundResource(R.drawable.phong)
            view3.setBackgroundResource(R.drawable.phong)
        }
        view3.setOnClickListener {
            view3.setBackgroundResource(R.drawable.phong_vien)
            view.setBackgroundResource(R.drawable.phong)
            view2.setBackgroundResource(R.drawable.phong)
        }
    }
    fun ketThuc(){
        val x = findViewById<View>(R.id.dau_x)
        x.setOnClickListener {
            finish()
        }
    }
}