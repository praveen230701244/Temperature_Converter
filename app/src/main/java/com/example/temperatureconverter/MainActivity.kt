package com.example.temperatureconverter

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etTemperature = findViewById<EditText>(R.id.et_temperature)
        val btnCtoF = findViewById<Button>(R.id.btn_c_to_f)
        val btnFtoC = findViewById<Button>(R.id.btn_f_to_c)
        val tvResult = findViewById<TextView>(R.id.tv_result)

        btnCtoF.setOnClickListener {

            val input = etTemperature.text.toString()

            if (input.isEmpty()) {
                Toast.makeText(this, "Enter temperature value", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val celsius = input.toDouble()
            val fahrenheit = (celsius * 9 / 5) + 32

            tvResult.text = "Result: %.2f °F".format(fahrenheit)
        }

        btnFtoC.setOnClickListener {

            val input = etTemperature.text.toString()

            if (input.isEmpty()) {
                Toast.makeText(this, "Enter temperature value", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val fahrenheit = input.toDouble()
            val celsius = (fahrenheit - 32) * 5 / 9

            tvResult.text = "Result: %.2f °C".format(celsius)
        }
    }
}