package com.example.lifehackapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class QuizActivity : AppCompatActivity() {
    var index = 0
    var score = 0

    lateinit var questionText: TextView
    lateinit var feedbackText: TextView

    val questions = arrayOf(
        "Using more RAM always makes a program run faster",
        "A program with no errors will always produce correct results",
        "Background app can effect battery life even when not in use ",
        "All programming languages require compilation before execution ",
        "Cloud storage means your files are stored only on your device",
        "SSD storage improves computer perfomance even if RAM stays tye same",
        "Using stronger password reduces the risk of brute-force attacks",
        "Higher screen resolution always improves gaming perfomance",
        "Encryption makes data compltely impossible to hack",
        "Two-factor authentication only works when you have internet access"
    )

    val answers = arrayOf(
        false, // RAM
        false, // No errors
        true,  // Background app
        false, // All languages compile
        false, // Cloud storage
        true,  // SSD
        true,  // Stronger password
        false, // Higher resolution
        false, // Encryption
        false  // 2FA
    )

    val explanations = arrayOf(
        "False: More RAM helps only if the system is running out of memory; otherwise it won't increase speed.",
        "False: Programs can have logical errors even without syntax errors.",
        "True: Apps still use power in the background.",
        "False: Some languages are interpreted.",
        "False: Data is stored on remote servers.",
        "True: SSDs are faster than HDDs.",
        "True: Strong passwords are harder to crack.",
        "False: Higher resolution can reduce performance.",
        "False: Encryption is secure but not impossible to crack.",
        "False: Some 2FA methods work offline."
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_quiz)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        questionText = findViewById(R.id.questionText)
        feedbackText = findViewById(R.id.feedbackText)

        val hackButton = findViewById<Button>(R.id.hackButton)
        val mythButton = findViewById<Button>(R.id.mythButton)
        val nextButton = findViewById<Button>(R.id.nextButton)

        loadQuestion()

        hackButton.setOnClickListener { checkAnswer(true) }
        mythButton.setOnClickListener { checkAnswer(false) }

        nextButton.setOnClickListener {
            index++
            if (index < questions.size) {
                loadQuestion()
                feedbackText.text = ""
            } else {
                val intent = Intent(this, ScoreScreen::class.java)
                intent.putExtra("score", score)
                intent.putExtra("total", questions.size)
                startActivity(intent)
                finish()
            }
        }
    }

    fun loadQuestion() {
        questionText.text = questions[index]
    }

    fun checkAnswer(userAnswer: Boolean) {
        if (userAnswer == answers[index]) {
            feedbackText.text = "Correct! 🎉\n${explanations[index]}"
            score++
        } else {
            feedbackText.text = "Wrong! ❌\n${explanations[index]}"
        }
    }
}
