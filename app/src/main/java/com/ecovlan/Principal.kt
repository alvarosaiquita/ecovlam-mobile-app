package com.ecovlan

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.provider.Settings.Global.putString
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import kotlinx.android.synthetic.main.activity_principal.*

enum class ProviderType{
    CORREO,
    GOOGLE
}

private const val CORREO = "correo"
private const val PROVEEDOR = "proveedor"

class Principal : AppCompatActivity() {
    //private lateinit var nombreReciclador:String
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportActionBar?.hide() //Quita la barra de acción
        this.getWindow().setBackgroundDrawableResource(R.drawable.color_degradado1) //Color degradado a la barra de estado
        setContentView(R.layout.activity_principal)
        val fragmentoPrincipal = PrincipalFragment()
        val fragmentoMapa = MapaFragment()
        val fragmentoMovimientos = MovimientosFragment()
        val fragmentoPerfil = PerfilFragment()
        val ventanaMapa: Intent = Intent(applicationContext, Mapa::class.java)
        val ventanaPrincipal: Intent = Intent(applicationContext, Principal::class.java)

        //Atrapando los datos enviados desde Login
        val bundle:Bundle? = intent.extras
        val email:String? = bundle?.getString("email")
        val provider:String? = bundle?.getString("provider")

        //Obtencióm del nombre del reciclador
        lateinit var nombreReciclador:String
        db.collection("Reciclador").document(email!!).get().addOnSuccessListener {
            nombreReciclador = it.get("nombre") as String

            val bundle = Bundle()
            bundle.putString(CORREO,email)
            bundle.putString(PROVEEDOR,provider)
            fragmentoPrincipal.arguments = bundle
            fragmentoPerfil.arguments = bundle
            fragmentoMovimientos.arguments = bundle

            //Fragmento por defecto
            setCurrentFragment(fragmentoPrincipal, "Hola, $nombreReciclador")
        }

        //Guardado de datos luego de cerrar app
        val prefs:SharedPreferences.Editor = getSharedPreferences(getString(R.string.prefs_file),
            Context.MODE_PRIVATE).edit()
        prefs.putString(CORREO,email)
        prefs.putString(PROVEEDOR,provider)
        prefs.apply()

        bottomNavigationView.setOnItemSelectedListener {
            //Envio del email y el proveedor al fragmento perfil reciclador
            /*val bundle = Bundle()
            bundle.putString(CORREO,email)
            bundle.putString(PROVEEDOR,provider)
            fragmentoPrincipal.arguments = bundle
            fragmentoPerfil.arguments = bundle*/

            val bundleMov = Bundle()
            bundleMov.putString(CORREO,email)
            fragmentoMovimientos.arguments=bundleMov

            when(it.itemId){
                R.id.principal -> {
                    setCurrentFragment(fragmentoPrincipal,"Hola, $nombreReciclador")
                    true
                }
                R.id.mapa -> {
                    val mapaIntent:Intent = Intent(this,Mapa::class.java).apply {
                        putExtra("email",email)
                        putExtra("provider",provider)}
                    startActivity(mapaIntent)
                    var txtSeccionmapa:TextView = findViewById(R.id.txtSeccionmapa)
                    txtSeccionmapa.setText("Puntos Verdes")
                    true
                }
                R.id.movimientos -> {
                    setCurrentFragment(fragmentoMovimientos,"Movimientos")
                    true
                }
                R.id.perfil -> {
                    setCurrentFragment(fragmentoPerfil,"")
                    true
                }
                else -> false
            }
        }
    }

    private fun setCurrentFragment(fragment: Fragment,titulo: String){
        supportFragmentManager.beginTransaction().apply {
            replace(R.id.frameLayout,fragment)
            var txtSeccion:TextView = findViewById(R.id.txtSeccion)
            txtSeccion.setText(titulo)
            commit()
        }
    }
}