package com.ecovlan

import android.annotation.SuppressLint
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView
import kotlinx.android.synthetic.main.activity_principal.bottomNavigationView
import kotlinx.android.synthetic.main.activity_principal2.bottomNavigationView2

class Principal2 : AppCompatActivity() {

    //@SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportActionBar?.hide() //Quita la barra de acción
        this.getWindow().setBackgroundDrawableResource(R.drawable.color_degradado1) //Color degradado a la barra de estado
        setContentView(R.layout.activity_principal2)
        val fragmentoMovimientos = MovimientosFragment()
        val fragmentoPerfil = PerfilFragmento()
        bottomNavigationView2.setOnItemSelectedListener {
            when(it.itemId){
                R.id.principal2 -> {
                    val ventanaPrincipal: Intent = Intent(applicationContext, Principal::class.java)
                    startActivity(ventanaPrincipal)
                    true
                }
                R.id.mapa2 -> {
                    val ventanaMapa: Intent = Intent(applicationContext, Principal2::class.java)
                    startActivity(ventanaMapa)
                    true
                }
                R.id.movimientos2 -> {
                    setCurrentFragment(fragmentoMovimientos,"Movimientos")
                    true
                }
                R.id.perfil2 -> {
                    setCurrentFragment(fragmentoPerfil,"")
                    true
                }
                else -> false
            }
        }
    }

    private fun setCurrentFragment(fragment: Fragment,titulo: String){
        supportFragmentManager.beginTransaction().apply {
            replace(R.id.frameLayoutmapa,fragment)
            var txtSeccion2:TextView = findViewById(R.id.txtSeccion2)
            txtSeccion2.setText(titulo)
            commit()
        }
    }
}