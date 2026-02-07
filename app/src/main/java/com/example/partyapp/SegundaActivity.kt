package com.example.partyapp

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SegundaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_segunda) // Asegúrate que este nombre coincida con tu XML

        // Configuración de bordes
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // --- LÓGICA PARA RECIBIR DATOS ---

        // 1. Referenciar el TextView
        val tvResultado = findViewById<TextView>(R.id.tvResultado)

        // 2. Obtener el dato del Intent
        // Usamos la misma clave "DATO_PARTY" que definimos en MainActivity
        val datoRecibido = intent.getStringExtra("DATO_PARTY")

        // 3. Mostrarlo en pantalla
        if (datoRecibido != null) {
            tvResultado.text = "Bienvenido a la fiesta: $datoRecibido"
        }
    }
}