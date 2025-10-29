package com.example.myapplication

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity5 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main5)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        back()
        val recyclerView = findViewById<RecyclerView>(R.id.recycler_view)

        val ringtoneList = listOf(
            Modelac5("Sound 0", name2 = "Default Sound 1 Audio", true),
            Modelac5("Sound 1", name2 = "Default Sound 1 Audio", false),
            Modelac5("Sound 2", name2 = "Default Sound 1 Audio", false),
            Modelac5("Sound 3", name2 = "Default Sound 1 Audio", false),
            Modelac5("Sound 4", name2 = "Default Sound 1 Audio", false),
            Modelac5("Sound 5", name2 = "Default Sound 1 Audio", false)
        )

        val adapter = Adapterac5(ringtoneList.toMutableList()) { selected ->
            Toast.makeText( this, "Selected: ${selected.name1}", Toast.LENGTH_SHORT).show()
        }

        recyclerView.adapter = adapter
    }
    fun back (){
        val x = findViewById<View>(R.id.dau_mui_ten)
        x.setOnClickListener {
            finish()
        }

    }
}