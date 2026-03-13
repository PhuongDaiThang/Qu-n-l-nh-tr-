package com.example.myapplication

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class L41CalculatorActivity : AppCompatActivity() {

    private lateinit var etNumber1: EditText
    private lateinit var etNumber2: EditText
    private lateinit var spinnerCalculations: Spinner
    private lateinit var tvResult: TextView
    private lateinit var btnAdd: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.l4_1calculator)

        etNumber1 = findViewById(R.id.etNumber1)
        etNumber2 = findViewById(R.id.etNumber2)
        spinnerCalculations = findViewById(R.id.spinnerCalculations)
        tvResult = findViewById(R.id.tvResult)
        btnAdd = findViewById(R.id.btnAdd)

        val calculations = arrayOf("+", "-", "*", "/")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, calculations)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerCalculations.adapter = adapter

        btnAdd.setOnClickListener {
            calculate()
        }
    }

    private fun calculate() {
        val num1Str = etNumber1.text.toString()
        val num2Str = etNumber2.text.toString()

        if (num1Str.isEmpty() || num2Str.isEmpty()) {
            tvResult.text = "Result: Please enter both numbers"
            return
        }

        val num1 = num1Str.toDouble()
        val num2 = num2Str.toDouble()
        val operator = spinnerCalculations.selectedItem.toString()

        val result = when (operator) {
            "+" -> num1 + num2
            "-" -> num1 - num2
            "*" -> num1 * num2
            "/" -> {
                if (num2 == 0.0) {
                    "Cannot divide by zero"
                } else {
                    num1 / num2
                }
            }
            else -> "Invalid operation"
        }

        tvResult.text = "Result: $result"
    }
}
