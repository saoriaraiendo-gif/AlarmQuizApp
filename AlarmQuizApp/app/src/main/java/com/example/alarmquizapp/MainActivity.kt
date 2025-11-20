package com.example.alarmquizapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.setAlarmButton).setOnClickListener {
            startActivity(Intent(this, SetAlarmActivity::class.java))
        }

        findViewById<Button>(R.id.addQuestionButton).setOnClickListener {
            startActivity(Intent(this, AddQuestionActivity::class.java))
        }
    }
}
