package com.example.app1

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.datepicker.MaterialDatePicker
import com.google.android.material.textfield.TextInputEditText
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

class MainActivity3 : AppCompatActivity() {

    private val formatoFecha = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main3)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        formatoFecha.timeZone = TimeZone.getTimeZone("UTC")

        val campoFecha = findViewById<TextInputEditText>(R.id.tiefechanacimiento)
        campoFecha.setOnClickListener { mostrarCalendario(campoFecha) }

        val tipoDocumento = findViewById<AutoCompleteTextView>(R.id.acttipodocumento)
        val opciones = arrayOf("Cédula", "Pasaporte")
        tipoDocumento.setAdapter(
            ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, opciones)
        )
        tipoDocumento.setOnClickListener { tipoDocumento.showDropDown() }
    }

    private fun mostrarCalendario(campo: TextInputEditText) {
        val calendario = MaterialDatePicker.Builder.datePicker()
            .setTitleText("Fecha de nacimiento")
            .build()
        calendario.addOnPositiveButtonClickListener { fecha ->
            campo.setText(formatoFecha.format(Date(fecha)))
        }
        calendario.show(supportFragmentManager, "calendario_fecha")
    }
}
