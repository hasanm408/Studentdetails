package com.example.studentdetails

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnBasic = findViewById<Button>(R.id.btnBasic)
        val btnMarks = findViewById<Button>(R.id.btnMarks)

        // Load default fragment
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, FragmentStudentBasic())
            .commit()

        btnBasic.setOnClickListener {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, FragmentStudentBasic())
                .commit()
        }

        btnMarks.setOnClickListener {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, FragmentStudentMark())
                .commit()
        }
    }
}