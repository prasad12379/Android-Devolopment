package com.example.secondapplication

import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)
        val bg=findViewById<LinearLayout>(R.id.layoutt) //to access bg layout for change color
        val btn1=findViewById<Button>(R.id.dark)
        val btn2=findViewById<Button>(R.id.yellow)

        btn1.setOnClickListener {
            //change bg to dark
            bg.setBackgroundResource(R.color.dark) //resource->color->dark
        }
        btn2.setOnClickListener {
            //change color to yellow
            bg.setBackgroundResource(R.color.yellow)
        }


    }
}