package com.example.arnoldwellnesshub

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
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
        // find the buttons by the use of ids
        val diets= findViewById<Button>(R.id.diets)
        // create an intent to the page
        diets.setOnClickListener {
            val diet_Intent = Intent(applicationContext, Diets::class.java)
            startActivity(diet_Intent)
        }//end listener
        val exercise = findViewById<Button>(R.id.Exercise)

        exercise.setOnClickListener {
            val exercise_Intent = Intent(applicationContext, Exercise::class.java)
            startActivity(exercise_Intent)
        }//end listener
        val healthTips = findViewById<Button>(R.id.healthtips)

        healthTips.setOnClickListener {
            val healthTip_Intent = Intent (applicationContext,HealthTips::class.java)
            startActivity(healthTip_Intent)
        }//end listener
        // find the news button
        val news = findViewById<Button>(R.id.news)

        news.setOnClickListener {
            val newsPage = Intent(Intent.ACTION_VIEW,Uri.parse("https://globalwellnessinstitute.org/what-is-wellness/"))
            startActivity(newsPage)
        }
    }  //end main

}