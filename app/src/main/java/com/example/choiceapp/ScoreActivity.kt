package com.example.choiceapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ScoreActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_score)

        // get the score from previous screen
        val score = intent.getIntExtra("score", 0)

        val button = findViewById<Button>(R.id.btnFinish)
        val txtScore = findViewById<TextView>(R.id.txtScore)

        // check the users score and display a message
        if (score >= 3) {
            txtScore.text = "Healthy expert! Score: $score"
        } else {
            txtScore.text = "Learn more about healthy habits! Score: $score"
        }

        button.setOnClickListener {
            finishAffinity()
        }

    }
}