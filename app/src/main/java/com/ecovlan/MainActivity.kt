package com.ecovlan

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

//import kotlinx.android.synthetic.main.activity_main.*



class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        click_BotonRegistrar()
        click_BotonIngresar()
        click_BotonOlvidar()
    }

 /*   override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        return super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return super.onOptionsItemSelected(item)
    }*/

    //dar click en el boton de registrarse
    fun click_BotonRegistrar(){
        val botonregistrarseuno = findViewById<Button>(R.id.registrarseuno)
        botonregistrarseuno.setOnClickListener(){
        val ventanaRegistro: Intent = Intent(applicationContext, Registro::class.java)
            startActivity(ventanaRegistro)
        }
    }

    //dar click en el boton ingresar
    /*fun click_BotonIngresar(){
        val botoningresa = findViewById<Button>(R.id.ingresa)
       botoningresa.setOnClickListener(){
            val ventanaIngreso: Intent = Intent(applicationContext, Ingreso::class.java)
            startActivity(ventanaIngreso)
        }
    }*/
    fun click_BotonIngresar(){
        val botoningresa = findViewById<Button>(R.id.ingresa)
        botoningresa.setOnClickListener(){
            val ventanaPrincipal: Intent = Intent(applicationContext, Principal::class.java)
            startActivity(ventanaPrincipal)
        }
    }

    //dar click en el boton olvidar contraseña
    fun click_BotonOlvidar(){
        val TextoOlvido = findViewById<TextView>(R.id.olvido)
        TextoOlvido.setOnClickListener(){
            val ventanaOlvidoClave: Intent = Intent(applicationContext, OlvidoClave::class.java)
            startActivity(ventanaOlvidoClave)
        }
    }
}

