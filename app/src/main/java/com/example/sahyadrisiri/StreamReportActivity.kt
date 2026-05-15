package com.example.sahyadrisiri

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class StreamReportActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_stream_report)

        val btnBack = findViewById<ImageButton>(R.id.btnBack)
        val seekClarity = findViewById<SeekBar>(R.id.seekClarity)
        val tvClarityValue = findViewById<TextView>(R.id.tvClarityValue)
        val rgFlow = findViewById<RadioGroup>(R.id.rgFlow)
        val rgSmell = findViewById<RadioGroup>(R.id.rgSmell)
        val rgPollution = findViewById<RadioGroup>(R.id.rgPollution)
        val btnCalculate = findViewById<Button>(R.id.btnCalculate)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)
        val cardScore = findViewById<LinearLayout>(R.id.cardScore)
        val tvScore = findViewById<TextView>(R.id.tvScore)
        val tvCategory = findViewById<TextView>(R.id.tvCategory)
        val tvCategoryDesc = findViewById<TextView>(R.id.tvCategoryDesc)
        val scrollView = findViewById<ScrollView>(R.id.scrollView)

        btnBack.setOnClickListener { finish() }

        // SeekBar runs 0–4, display as 1–5
        seekClarity.max = 4
        seekClarity.progress = 2
        tvClarityValue.text = "3 / 5"

        seekClarity.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar, progress: Int, fromUser: Boolean) {
                tvClarityValue.text = "${progress + 1} / 5"
            }
            override fun onStartTrackingTouch(seekBar: SeekBar) {}
            override fun onStopTrackingTouch(seekBar: SeekBar) {}
        })

        btnCalculate.setOnClickListener {
            val clarityScore = seekClarity.progress + 1   // 1–5
            val flowIsHigh = rgFlow.checkedRadioButtonId == R.id.rbFlowHigh
            val smellNormal = rgSmell.checkedRadioButtonId == R.id.rbSmellNormal
            val pollutionNone = rgPollution.checkedRadioButtonId == R.id.rbPollutionNo

            val score = calculateScore(clarityScore, flowIsHigh, smellNormal, pollutionNone)
            val (category, description, colorHex) = categorise(score)

            tvScore.text = score.toString()
            tvCategory.text = category
            tvCategoryDesc.text = description
            tvCategory.setTextColor(Color.parseColor(colorHex))
            tvScore.setTextColor(Color.parseColor(colorHex))

            cardScore.visibility = View.VISIBLE

            // Smooth scroll to score card
            cardScore.post {
                scrollView.smoothScrollTo(0, cardScore.bottom)
            }
        }

        btnSubmit.setOnClickListener {
            Toast.makeText(
                this,
                "✅ Report submitted successfully! Thank you for contributing to river health data.",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    /**
     * Scoring logic:
     *  - Clarity (1–5) contributes up to 40 points  → clarity × 8
     *  - Flow High adds 10 points; Low adds 5
     *  - Smell Normal adds 25; Bad adds 0
     *  - No visible pollution adds 25; Yes adds 0
     *  Total max = 40 + 10 + 25 + 25 = 100
     */
    private fun calculateScore(
        clarity: Int,
        flowHigh: Boolean,
        smellNormal: Boolean,
        pollutionNone: Boolean
    ): Int {
        val clarityPoints = clarity * 8          // 8–40
        val flowPoints = if (flowHigh) 10 else 5
        val smellPoints = if (smellNormal) 25 else 0
        val pollutionPoints = if (pollutionNone) 25 else 0
        return clarityPoints + flowPoints + smellPoints + pollutionPoints
    }

    /** Returns Triple(category label, description, hex color) */
    private fun categorise(score: Int): Triple<String, String, String> = when {
        score >= 80 -> Triple(
            "✨ Excellent",
            "Water is in great condition.\nSafe for aquatic life and recreational use.",
            "#00E676"
        )
        score >= 60 -> Triple(
            "✅ Good",
            "Water quality is acceptable.\nMinor treatment may be needed for drinking.",
            "#69F0AE"
        )
        score >= 30 -> Triple(
            "⚠️ Poor",
            "Water shows signs of pollution.\nAvoid direct contact and report to authorities.",
            "#FFD740"
        )
        else -> Triple(
            "🚨 Critical",
            "Severely polluted water.\nDangerous to humans and wildlife. Report immediately!",
            "#FF5252"
        )
    }
}
