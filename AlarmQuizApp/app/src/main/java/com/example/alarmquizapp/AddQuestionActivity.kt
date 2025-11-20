package com.example.alarmquizapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class AddQuestionActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_question)

        val questionInput = findViewById<EditText>(R.id.questionInput)
        val answerInput = findViewById<EditText>(R.id.answerInput)
        val addButton = findViewById<Button>(R.id.addButton)

        val db = QuestionDatabase.getDatabase(this)
        val dao = db.questionDao()

        addButton.setOnClickListener {
            val questionText = questionInput.text.toString()
            val answerText = answerInput.text.toString()
            if (questionText.isNotEmpty() && answerText.isNotEmpty()) {
                lifecycleScope.launch {
                    dao.insert(Question(text = questionText, answer = answerText))
                    Toast.makeText(this@AddQuestionActivity, "追加しました", Toast.LENGTH_SHORT).show()
                    finish()
                }
            }
        }
    }
}
