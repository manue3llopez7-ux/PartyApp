package com.example.partyapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Configuración de los bordes de la pantalla (Edge-to-Edge)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // --- LÓGICA PARA PARTYAPP ---

        // 1. Referenciar los elementos del diseño XML
        // Asegúrate de que en tu activity_main.xml los IDs sean "etNombre" y "btnEnviar"
        val etNombre = findViewById<EditText>(R.id.etNombre)
        val btnEnviar = findViewById<Button>(R.id.btnEnviar)

        // 2. Programar el clic del botón
        btnEnviar.setOnClickListener {
            // Obtener el texto ingresado
            val mensaje = etNombre.text.toString()

            if (mensaje.isNotEmpty()) {
                // 3. Crear el Intent para ir a la segunda actividad
                // Nota: Reemplaza "SegundaActivity" con el nombre real de tu segunda clase
                val intent = Intent(this, SegundaActivity::class.java)

                // 4. Pasar el dato usando una clave única
                intent.putExtra("DATO_PARTY", mensaje)

                // 5. Iniciar la transición
                startActivity(intent)
            } else {
                etNombre.error = "Por favor, escribe algo"
            }
        }
    }
}