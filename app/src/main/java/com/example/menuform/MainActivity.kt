package com.example.menuform

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val num1 = findViewById<EditText>(R.id.num1)
        val num2 = findViewById<EditText>(R.id.num2)
        val result = findViewById<TextView>(R.id.txtResult)

        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val btnSub = findViewById<Button>(R.id.btnSub)
        val btnMul = findViewById<Button>(R.id.btnMul)
        val btnDiv = findViewById<Button>(R.id.btnDiv)

        btnAdd.setOnClickListener {
            val a = num1.text.toString().toDoubleOrNull()
            val b = num2.text.toString().toDoubleOrNull()
            if (a != null && b != null)
                result.text = "Ans : ${a + b}"
            else
                result.text = "Enter valid numbers"
        }

        btnSub.setOnClickListener {
            val a = num1.text.toString().toDoubleOrNull()
            val b = num2.text.toString().toDoubleOrNull()
            if (a != null && b != null)
                result.text = "Ans : ${a - b}"
            else
                result.text = "Enter valid numbers"
        }

        btnMul.setOnClickListener {
            val a = num1.text.toString().toDoubleOrNull()
            val b = num2.text.toString().toDoubleOrNull()
            if (a != null && b != null)
                result.text = "Ans : ${a * b}"
            else
                result.text = "Enter valid numbers"
        }

        btnDiv.setOnClickListener {
            val a = num1.text.toString().toDoubleOrNull()
            val b = num2.text.toString().toDoubleOrNull()
            if (a != null && b != null) {
                if (b != 0.0)
                    result.text = "Ans : ${a / b}"
                else
                    result.text = "Cannot divide by 0"
            } else
                result.text = "Enter valid numbers"
        }
    }
}
