package com.somaodonto.app

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.somaodonto.app.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnPatients.setOnClickListener {
            startActivity(Intent(this, PatientActivity::class.java))
        }

        binding.btnAppointments.setOnClickListener {
            startActivity(Intent(this, AppointmentActivity::class.java))
        }
    }
}