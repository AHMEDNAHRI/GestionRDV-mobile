package com.example.gestionrdv

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class PatientHomeActivity : AppCompatActivity() {
    private lateinit var tvWelcome: TextView
    private lateinit var btnTakeRdv: Button
    private lateinit var btnMyRdv: Button
    private lateinit var btnProfile: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_patient_home)

        tvWelcome = findViewById(R.id.tvWelcome)
        btnTakeRdv = findViewById(R.id.btnTakeRdv)
        btnMyRdv = findViewById(R.id.btnMyRdv)
        btnProfile = findViewById(R.id.btnProfile)

        val name = intent.getStringExtra("patientName")
        if (!name.isNullOrEmpty()) {
            tvWelcome.text = "${getString(R.string.welcome_patient)} $name"
        }

        btnTakeRdv.setOnClickListener {
            // TODO: remplacer par l'activité réelle de prise de RDV
            val intent = Intent(this@PatientHomeActivity, DummyActivity::class.java)
            startActivity(intent)
        }

        btnMyRdv.setOnClickListener {
            // TODO: remplacer par l'activité "Mes RDV"
            val intent = Intent(this@PatientHomeActivity, DummyActivity::class.java)
            startActivity(intent)
        }

        btnProfile.setOnClickListener {
            // TODO: remplacer par l'activité Profil
            val intent = Intent(this@PatientHomeActivity, DummyActivity::class.java)
            startActivity(intent)
        }
    }
}