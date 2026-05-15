package com.example.sahyadrisiri

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnStreamReport = findViewById<LinearLayout>(R.id.btnStreamReport)
        val btnHealthMap = findViewById<LinearLayout>(R.id.btnHealthMap)
        val btnAlertFeed = findViewById<LinearLayout>(R.id.btnAlertFeed)
        val btnEducationalWiki = findViewById<LinearLayout>(R.id.btnEducationalWiki)

        btnStreamReport.setOnClickListener {
            startActivity(Intent(this, StreamReportActivity::class.java))
        }

        btnHealthMap.setOnClickListener {
            startActivity(Intent(this, HealthMapActivity::class.java))
        }

        btnAlertFeed.setOnClickListener {
            startActivity(Intent(this, AlertFeedActivity::class.java))
        }

        btnEducationalWiki.setOnClickListener {
            startActivity(Intent(this, EducationalWikiActivity::class.java))
        }
    }
}
