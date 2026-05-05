package com.example.bmicalculator

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etHeight = findViewById<EditText>(R.id.etHeight)
        val etWeight = findViewById<EditText>(R.id.etWeight)
        val btnCalculate = findViewById<Button>(R.id.btnCalculate)
        val resultCard = findViewById<CardView>(R.id.resultCard)
        val tvBMI = findViewById<TextView>(R.id.tvBMI)
        val tvCategory = findViewById<TextView>(R.id.tvCategory)
        val tvAdvice = findViewById<TextView>(R.id.tvAdvice)

        btnCalculate.setOnClickListener {
            val heightStr = etHeight.text.toString()
            val weightStr = etWeight.text.toString()

            if (heightStr.isEmpty() || weightStr.isEmpty()) {
                Toast.makeText(this, "Please enter both height and weight", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val height = heightStr.toFloat() / 100 // convert cm to meters
            val weight = weightStr.toFloat()

            if (height <= 0 || weight <= 0) {
                Toast.makeText(this, "Please enter valid values", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val bmi = weight / (height * height)
            val bmiFormatted = String.format("%.1f", bmi)

            val (category, advice, color) = when {
                bmi < 18.5 -> Triple("Underweight", "Consider a balanced diet with more nutrients.", "#F59E0B")
                bmi < 25.0 -> Triple("Normal Weight", "Great job! Keep maintaining a healthy lifestyle.", "#10B981")
                bmi < 30.0 -> Triple("Overweight", "Consider more physical activity and a balanced diet.", "#F97316")
                else -> Triple("Obese", "Please consult a healthcare professional for guidance.", "#EF4444")
            }

            tvBMI.text = bmiFormatted
            tvCategory.text = category
            tvCategory.setTextColor(android.graphics.Color.parseColor(color))
            tvAdvice.text = advice
            resultCard.visibility = View.VISIBLE
        }
    }
}