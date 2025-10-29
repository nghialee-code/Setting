package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity6 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main6)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        back()
        val recyclerView = findViewById<RecyclerView>(R.id.RecyclerView_1)

        val list = listOf(
            Modelac6("Anime", true),
            Modelac6("Circle", false),
            Modelac6("Energy", false),
            Modelac6("Festival", false),
            Modelac6("Game", false),
            Modelac6("Music", false),
            Modelac6("Video", false),
            Modelac6("Setting", false),
            Modelac6("Circlek", false)
        )
        val adapter = Adapterac6(list.toMutableList()) { selected ->
            Toast.makeText(this, "Selected: ${selected.text}", Toast.LENGTH_SHORT).show()
            var intent = Intent(this, MainActivity7::class.java)
        }
        recyclerView.adapter = adapter

        val recyclerView1 = findViewById<RecyclerView>(R.id.RecyclerView_2)

        val list1 = listOf(
            Modelac6_2(R.drawable.anh_man_hinh_ac6_2,true),
            Modelac6_2(R.drawable.anh_man_hinh_ac6_2,false),
            Modelac6_2(R.drawable.anh_man_hinh_ac6_2,false),
            Modelac6_2(R.drawable.anh_man_hinh_ac6_2,false),
            Modelac6_2(R.drawable.anh_man_hinh_ac6_2,false),
            Modelac6_2(R.drawable.anh_man_hinh_ac6_2,false),
        )
        val adapter1 = Adapterac6_2(list1.toMutableList()) { selected ->
            //
            Toast.makeText(this, "Selected: ${selected.anh}", Toast.LENGTH_SHORT).show()
            var intent = Intent(this, MainActivity7::class.java)
            startActivity(intent,)

        }
        recyclerView1.adapter = adapter1
    }
    fun back(){
        val x = findViewById<View>(R.id.dau_mui_ten)
        x.setOnClickListener {
            finish()
        }

    }
}