package com.ecovlan

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.Toast

class Registro : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro)

        val botonrecuperar = findViewById<Button>(R.id.registrarse2)
        botonrecuperar.setOnClickListener {
            val mensaje = "Registro exitoso."
            Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show()
        }


    }
}