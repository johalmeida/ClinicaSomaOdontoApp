package com.somaodonto.app

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore
import com.somaodonto.app.databinding.ActivityAppointmentBinding

class AppointmentActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAppointmentBinding
    private val db = FirebaseFirestore.getInstance()
    private val appointmentList = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAppointmentBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnAddAppointment.setOnClickListener {
            val patientName = binding.etPatientName.text.toString().trim()
            val date = binding.etDate.text.toString().trim()
            val time = binding.etTime.text.toString().trim()

            if (patientName.isNotEmpty() && date.isNotEmpty() && time.isNotEmpty()) {
                val appointment = hashMapOf(
                    "patientName" to patientName,
                    "date" to date,
                    "time" to time
                )
                db.collection("appointments").add(appointment)
                    .addOnSuccessListener {
                        Toast.makeText(this, "Agendamento registrado!", Toast.LENGTH_SHORT).show()
                        binding.etPatientName.text?.clear()
                        binding.etDate.text?.clear()
                        binding.etTime.text?.clear()
                        loadAppointments()
                    }
                    .addOnFailureListener { e ->
                        Toast.makeText(this, "Erro: ${e.message}", Toast.LENGTH_SHORT).show()
                    }
            } else {
                Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show()
            }
        }

        loadAppointments()
    }

    private fun loadAppointments() {
        db.collection("appointments").orderBy("date").get().addOnSuccessListener { result ->
            appointmentList.clear()
            for (doc in result) {
                val patientName = doc.getString("patientName") ?: "Sem nome"
                val date = doc.getString("date") ?: "Sem data"
                val time = doc.getString("time") ?: "Sem hora"
                appointmentList.add("$patientName  —  $date  às  $time")
            }
            val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, appointmentList)
            binding.lvAppointments.adapter = adapter
        }
    }
}