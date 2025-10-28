package com.somaodonto.app

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore
import com.somaodonto.app.databinding.ActivityPatientBinding

class PatientActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPatientBinding
    private val db = FirebaseFirestore.getInstance()
    private val patientList = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPatientBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnAddPatient.setOnClickListener {
            val name = binding.etPatientName.text.toString().trim()
            val phone = binding.etPatientPhone.text.toString().trim()

            if (name.isNotEmpty() && phone.isNotEmpty()) {
                val patient = hashMapOf(
                    "name" to name,
                    "phone" to phone
                )
                db.collection("patients").add(patient)
                    .addOnSuccessListener {
                        Toast.makeText(this, "Paciente cadastrado!", Toast.LENGTH_SHORT).show()
                        binding.etPatientName.text?.clear()
                        binding.etPatientPhone.text?.clear()
                        loadPatients()
                    }
                    .addOnFailureListener { e ->
                        Toast.makeText(this, "Erro: ${e.message}", Toast.LENGTH_SHORT).show()
                    }
            } else {
                Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show()
            }
        }

        loadPatients()
    }

    private fun loadPatients() {
        db.collection("patients").orderBy("name").get().addOnSuccessListener { result ->
            patientList.clear()
            for (doc in result) {
                val name = doc.getString("name") ?: "Sem nome"
                val phone = doc.getString("phone") ?: ""
                patientList.add("$name  •  $phone")
            }
            val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, patientList)
            binding.lvPatients.adapter = adapter
        }
    }
}