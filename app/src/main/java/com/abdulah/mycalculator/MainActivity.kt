package com.abdulah.mycalculator

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var currentInput = ""
    private var firstNumber = 0.0
    private var operator = ""
    private var isNewInput = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val display = findViewById<TextView>(R.id.tvResult)

        val numberButtons = mapOf(
            R.id.btn0 to "0", R.id.btn1 to "1", R.id.btn2 to "2",
            R.id.btn3 to "3", R.id.btn4 to "4", R.id.btn5 to "5",
            R.id.btn6 to "6", R.id.btn7 to "7", R.id.btn8 to "8",
            R.id.btn9 to "9"
        )

        for ((id, value) in numberButtons) {
            findViewById<Button>(id).setOnClickListener {
                if (isNewInput) { currentInput = ""; isNewInput = false }
                currentInput += value
                display.text = currentInput
            }
        }

        val operatorAction = { op: String ->
            firstNumber = currentInput.toDoubleOrNull() ?: 0.0
            operator = op
            isNewInput = true
        }

        findViewById<Button>(R.id.btnAdd).setOnClickListener { operatorAction("+") }
        findViewById<Button>(R.id.btnSub).setOnClickListener { operatorAction("-") }
        findViewById<Button>(R.id.btnMul).setOnClickListener { operatorAction("*") }
        findViewById<Button>(R.id.btnDiv).setOnClickListener { operatorAction("/") }

        findViewById<Button>(R.id.btnEqual).setOnClickListener {
            val secondNumber = currentInput.toDoubleOrNull() ?: 0.0
            val result = when (operator) {
                "+" -> firstNumber + secondNumber
                "-" -> firstNumber - secondNumber
                "*" -> firstNumber * secondNumber
                "/" -> if (secondNumber != 0.0) firstNumber / secondNumber else Double.NaN
                else -> secondNumber
            }
            currentInput = if (result % 1 == 0.0) result.toInt().toString() else result.toString()
            display.text = currentInput
            isNewInput = true
        }

        findViewById<Button>(R.id.btnClear).setOnClickListener {
            currentInput = ""
            firstNumber = 0.0
            operator = ""
            display.text = "0"
        }
    }
}