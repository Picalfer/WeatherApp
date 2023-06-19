package com.example.weatherapp

import android.annotation.SuppressLint
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import org.jetbrains.anko.doAsync
import org.json.JSONObject
import java.net.URL

class MainActivity : AppCompatActivity() {

    private var userField: EditText? = null
    private var mainBtn: Button? = null
    private var resultInfo: TextView? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        userField = findViewById(R.id.user_field)
        mainBtn = findViewById(R.id.main_btn)
        resultInfo = findViewById(R.id.result_info)

        mainBtn?.setOnClickListener {
            Log.d("INFO", "Button clicked")
            if (userField?.text?.toString()?.trim()?.equals("")!!)
                Toast.makeText(this, "Введите город", Toast.LENGTH_LONG).show()
            else {
                val city: String = userField?.text.toString()
                val key: String = "424dc2bac3e98a3d013679571cb79a11"
                val url: String =
                    "https://api.openweathermap.org/data/2.5/weather?q=$city&appid=$key"

                doAsync {
                    val apiResponse = URL(url).readText()
                    Log.d("INFO", apiResponse)

                    val weather = JSONObject(apiResponse).getJSONArray("weather")
                    val desk = weather.getJSONObject(0).getString("description")

                    val main = JSONObject(apiResponse).getJSONObject("main")
                    val temp = main.getInt("temp")
                    val tempC = (temp - 273).toString()

                    resultInfo?.text = "Температура: $tempC\n$desk"
                }
            }

        }
    }


}