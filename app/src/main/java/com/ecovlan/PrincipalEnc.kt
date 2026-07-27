package com.ecovlan

import android.content.Context
import android.content.SharedPreferences
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView
import androidx.fragment.app.Fragment
import kotlinx.android.synthetic.main.activity_principal_enc.*

private const val CORREO_ENCARGADO = "correo"
private const val PROVEEDOR_ENCARGADO = "proveedor"

class PrincipalEnc : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportActionBar?.hide() //Quita la barra de acción
        this.getWindow().setBackgroundDrawableResource(R.color.color_verde_claro) //Color degradado a la barra de estado
        setContentView(R.layout.activity_principal_enc)

        val fragmentoPrincipalEnc = FragmentoPrincipalEnc()
        val fragmentoMovimientosEnc = FragmentoMovimientosEnc()
        val fragmentoPerfilEnc = FragmentoPerfilEnc()

        //Fragmento por defecto
        setCurrentFragment(fragmentoPrincipalEnc,"")

        //Atrapando los datos enviados desde Login
        val bundle:Bundle? = intent.extras
        val email:String? = bundle?.getString(CORREO_ENCARGADO)
        val provider:String? = bundle?.getString(PROVEEDOR_ENCARGADO)

        //Guardado de datos luego de cerrar app
        val prefs: SharedPreferences.Editor = getSharedPreferences(getString(R.string.prefs_file),
            Context.MODE_PRIVATE).edit()
        prefs.putString(CORREO_ENCARGADO,email)
        prefs.putString(PROVEEDOR_ENCARGADO,provider)
        prefs.apply()

        btnNavViewPE.setOnItemSelectedListener {
            //Envio del email al fragmento principal y perfil del encargado
            val bundle = Bundle()
            bundle.putString(CORREO_ENCARGADO,email)
            bundle.putString(PROVEEDOR_ENCARGADO,provider)
            fragmentoPerfilEnc.arguments = bundle
            fragmentoPrincipalEnc.arguments = bundle
            fragmentoMovimientosEnc.arguments = bundle

            when(it.itemId){
                R.id.principalEnc -> {
                    setCurrentFragment(fragmentoPrincipalEnc,"")
                    true
                }
                R.id.movimientosEnc -> {
                    setCurrentFragment(fragmentoMovimientosEnc,"Movimientos")
                    true
                }
                R.id.perfilEnc -> {
                    setCurrentFragment(fragmentoPerfilEnc,"")
                    true
                }
                else -> false
            }
        }
    }

    private fun setCurrentFragment(fragment: Fragment, titulo: String){
        supportFragmentManager.beginTransaction().apply {
            replace(R.id.frameLayoutPE,fragment)
            /*var txtSeccion: TextView = findViewById(R.id.txtSeccionPE)
            txtSeccion.setText(titulo)*/
            commit()
        }
    }
}