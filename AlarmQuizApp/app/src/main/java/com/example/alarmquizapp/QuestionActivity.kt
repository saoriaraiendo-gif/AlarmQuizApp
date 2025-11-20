package com.example.alarmquizapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class QuestionActivity : AppCompatActivity() {
    private lateinit var correctAnswer: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_question)

        val questionTextView = findViewById<TextView>(R.id.questionText)
        val answerInput = findViewById<EditText>(R.id.answerInput)
        val submitButton = findViewById<Button>(R.id.submitButton)

        val db = QuestionDatabase.getDatabase(this)
        val dao = db.questionDao()

        lifecycleScope.launch {
            val question = dao.getRandomQuestion()
            questionTextView.text = question.text
            correctAnswer = question.answer
        }

        submitButton.setOnClickListener {
            val userAnswer = answerInput.text.toString()
            if (userAnswer.equals(correctAnswer, ignoreCase = true)) {
                stopService(Intent(this, AlarmService::class.java))
                Toast.makeText(this, "正解！アラーム停止", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "不正解！もう一度", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
