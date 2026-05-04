package com.example.lifehackapp

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ReviewScreen : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_review_screen)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val layout = findViewById<LinearLayout>(R.id.reviewLayout)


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


        val answers = arrayOf(false, true, false, true, false)



        for (i in questions.indices) {

            val tv = TextView(this)

            val answerText = if (answers[i]) "Hack" else "Myth"

            tv.text = "${questions[i]}\nAnswer: $answerText\n"

            tv.setPadding(0, 0, 0, 20)

            layout.addView(tv)
        }
    }
}


