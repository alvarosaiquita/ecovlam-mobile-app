package com.ecovlan

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton

class Ingreso : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ingreso)
        click_BotonMapa()
        click_BotonInferior()
    }
    fun click_BotonMapa(){
        val botonImagenmapa = findViewById<ImageButton>(R.id.btnMapa)
        botonImagenmapa.setOnClickListener(){
            val ventanaMapa: Intent = Intent(applicationContext, Mapa::class.java)
            startActivity(ventanaMapa)

        }
    }
    fun click_BotonInferior(){
        val botonInferior = findViewById<Button>(R.id.btnInferior)
        botonInferior.setOnClickListener(){
            val ventanaFragmentos: Intent = Intent(applicationContext, Principal::class.java)
            startActivity(ventanaFragmentos)

        }
    }
}