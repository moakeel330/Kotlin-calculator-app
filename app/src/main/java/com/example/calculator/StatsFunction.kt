package com.example.calculator

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast

class StatsFunction : AppCompatActivity() {
    private var numberInput : TextView? = null
    private var memoryOutput : TextView? = null
    private var answerDisplay : TextView? = null
    private val numbersInput = IntArray(10)
    private var index = 0


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_stats_function)

        numberInput = findViewById(R.id.numberInput)
        memoryOutput = findViewById(R.id.memoryOutput)
        answerDisplay = findViewById(R.id.answerDisplay)

        val addNumBtn = findViewById<Button>(R.id.addNumBtn)
        val clearBtn = findViewById<Button>(R.id.clearBtn)
        val averageBtn = findViewById<Button>(R.id.averageBtn)
        val minMaxBtn = findViewById<Button>(R.id.minMaxBtn)
        val btnBasic = findViewById<Button>(R.id.btnBasic)

        addNumBtn.setOnClickListener()
        {
            addNumbers()
        }
        clearBtn.setOnClickListener()
        {
            clear()
        }
        averageBtn.setOnClickListener()
        {
            average()
        }
        minMaxBtn.setOnClickListener()
        {
            minMax()
        }
        btnBasic.setOnClickListener()
        {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }
    private fun clear(){
        index = 0
        memoryOutput?.text = ""
    }
    private fun addNumbers(){
        val numbers = numberInput?.text.toString().toIntOrNull()
        if (numbers != null) {
            if (index < 10) {
                numbersInput[index] = numbers
                index++
                memoryOutput?.text =  "${numbersInput.take(index).joinToString(", ")}"
                numberInput?.text = ""
            } else {
                numberInput?.error = "Max numbers reached"
                Toast.makeText(this, "Max numbers is 10", Toast.LENGTH_LONG).show()
                numberInput?.text = ""
            }
        } else {
            numberInput?.error = "Number needed"
            Toast.makeText(this, "No numbers entered", Toast.LENGTH_LONG).show()
        }
    }

    private fun average(){
        if (index > 0){
            var sum = 0
            for (i in 0 until index){
                sum += numbersInput[i]
            }
            val average = sum.toDouble() / index
            answerDisplay?.text = "Average = $average"
        }else{
            answerDisplay?.text = "Average = 0"
        }
    }

    private fun minMax(){
        if (index > 0){
            var min = numbersInput[0]
            var max = numbersInput[0]

            for (i in 1 until index){
                if (numbersInput[i] < min){
                    min = numbersInput[i]
                }
                if (numbersInput[i] > max){
                    max = numbersInput[i]
                }
            }
            answerDisplay?.text = "Min = $min and Max = $max"
        }else{
            answerDisplay?.text = "Min = 0 and Max = 0"
        }
    }

}