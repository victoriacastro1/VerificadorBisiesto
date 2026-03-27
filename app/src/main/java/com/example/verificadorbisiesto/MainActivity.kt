package com.example.verificadorbisiesto
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.time.LocalDate
import java.time.format.DateTimeFormatter

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnVerificar = findViewById<Button>(R.id.btnVerificar)
        val tvResultado = findViewById<TextView>(R.id.tvResultado)

        btnVerificar.setOnClickListener {
            val fechaActual = LocalDate.now()
            val anio = fechaActual.year

            val esBisiesto = fechaActual.isLeapYear

            val formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")
            val fechaFormateada = fechaActual.format(formatter)

            val mensajeBisiesto = if (esBisiesto) {
                "es un año bisiesto."
            } else {
                "no es un año bisiesto."
            }
            
            tvResultado.text = "Fecha actual: $fechaFormateada\nEl año $anio $mensajeBisiesto"
        }
    }
}