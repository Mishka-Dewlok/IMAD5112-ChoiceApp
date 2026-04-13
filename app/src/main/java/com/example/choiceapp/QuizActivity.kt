package com.example.choiceapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class QuizActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_quiz)

        // make sure to set all counters to 0
        var index = 0
        var score = 0

        // boolean var to check if the user has already picked an answer
        var answered = false

        // first array to ask the question
        val questions = arrayOf(
            "Drinking water is healthy",
            "Sleeping 2 hours is enough",
            "Exercise is good for your body",
            "Eating too much sugar is healthy"
        )

        // second array to hold the corresponding answer
        val answers = arrayOf(
            true,
            false,
            true,
            false
        )

        // variables for each component
        val txtQuestion = findViewById<TextView>(R.id.txtQuestion)
        val txtFeedback = findViewById<TextView>(R.id.txtFeedback)

        val btnTrue = findViewById<Button>(R.id.btnTrue)
        val btnFalse = findViewById<Button>(R.id.btnFalse)
        val btnNext = findViewById<Button>(R.id.btnNext)

// show first question
        txtQuestion.text = questions[index]

// TRUE button
        btnTrue.setOnClickListener {

            if (answered == false) {

                if (answers[index] == true) {
                    txtFeedback.text = "Correct!"
                    score++
                } else {
                    txtFeedback.text = "Incorrect!"
                }

                answered = true  //mark as answered, you can’t answer again until the next question.
            }
        }

// FALSE button
        btnFalse.setOnClickListener {

            if (answered == false) {

                if (answers[index] == false) {
                    txtFeedback.text = "Correct!"
                    score++
                } else {
                    txtFeedback.text = "Incorrect!"
                }

                answered = true  //mark as answered, you can’t answer again until the next question.
            }
        }

// NEXT button
        btnNext.setOnClickListener {

            index++ // go to the next question
            answered = false   // reset for next question


            // check if there are any more questions from the index to ask
            if (index < questions.size) {

                txtQuestion.text = questions[index]
                txtFeedback.text = ""

            } else {

                // go to next screen and take the score across
                val intent = Intent(this, ScoreActivity::class.java)
                intent.putExtra("score", score)
                startActivity(intent)

            }
        }
    }
}