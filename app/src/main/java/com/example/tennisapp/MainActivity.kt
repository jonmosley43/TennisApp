package com.example.tennisapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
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

        val tennis = Tennis()

        val game1 = findViewById<TextView>(R.id.game1)
        val game2 = findViewById<TextView>(R.id.game2)
        val score1 = findViewById<TextView>(R.id.score1)
        val score2 = findViewById<TextView>(R.id.score2)
        val winner = findViewById<TextView>(R.id.winner)
        val button1 = findViewById<Button>(R.id.button1)
        val button2 = findViewById<Button>(R.id.button2)

        fun update() {
            score1.text = tennis.getp1Score()
            score2.text = tennis.getp2Score()
            game1.text = tennis.getp1Games()
            game2.text = tennis.getp2Games()
            winner.text = tennis.getWinner()
            if (tennis.getWon()) {
                button1.isEnabled = false
                button2.isEnabled = false
            }
        }

        button1.setOnClickListener {
            tennis.p1()
            update()
        }

        button2.setOnClickListener {
            tennis.p2()
            update()
        }
    }
}