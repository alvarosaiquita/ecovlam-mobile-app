package com.ecovlan

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.Toast

class OlvidoClave : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_olvido_clave)

        val botonrecuperar = findViewById<Button>(R.id.btnrecuperar)
        botonrecuperar.setOnClickListener {
            val mensaje = "Se envió un mail de confirmación a su casilla."
            Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show()
        }
    }
}