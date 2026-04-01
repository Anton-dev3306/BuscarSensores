package com.example.sensores

import android.annotation.SuppressLint
import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorManager
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

@SuppressLint("StaticFieldLeak")
private lateinit var listView: ListView
private lateinit var sensorManager: SensorManager

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        listView = findViewById(R.id.sensorListView)

        sensorManager = getSystemService(SENSOR_SERVICE) as SensorManager

        val sensores: List<Sensor> = sensorManager.getSensorList(Sensor.TYPE_ALL)

        val sensorNames = sensores.map { sensor ->
            "${sensor.name} (${sensor.vendor})"
        }

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            sensorNames
        )

        listView.adapter = adapter
    }

}
