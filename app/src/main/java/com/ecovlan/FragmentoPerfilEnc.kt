package com.ecovlan

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import com.google.firebase.auth.FirebaseAuth
import kotlinx.android.synthetic.main.activity_canje_emprendedor.*
import kotlinx.android.synthetic.main.activity_otorgar_puntos.*
import kotlinx.android.synthetic.main.fragment_perfil.*
import kotlinx.android.synthetic.main.fragmento_perfil_enc.*

private const val CORREO_ENCARGADO = "correo"
private const val PROVEEDOR_ENCARGADO = "proveedor"

class FragmentoPerfilEnc : Fragment() {

    private var correo: String? = null
    private var puntoVerde: String? = null
    private var proveedor: String? = null
    private lateinit var txtCorreo:TextView
    private lateinit var txtPuntoVerde:TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            correo = it.getString(CORREO_ENCARGADO)
            proveedor = it.getString(PROVEEDOR_ENCARGADO)
        }

    }

    private fun cerrarSesion(){
        btnCerrarSesionPE.setOnClickListener {
            val builder = AlertDialog.Builder(this.requireContext())
            builder.setMessage(
                "¿Desea cerrar sesión?"
            )
            builder.setPositiveButton("Sí") { _, _ ->
                //Borrado de datos luego de cerrar sesion
                val prefs: SharedPreferences.Editor = this.requireActivity().getSharedPreferences(getString(R.string.prefs_file),
                    Context.MODE_PRIVATE).edit()
                prefs.clear()
                prefs.apply()

                FirebaseAuth.getInstance().signOut()
                val loginIntent: Intent = Intent(this.context,Login::class.java)
                startActivity(loginIntent)
                requireActivity().finish()
            }
            builder.setNegativeButton("No") { _, _ ->
                //Toast.makeText(this, "Operación cancelada", Toast.LENGTH_SHORT).show()
            }
            val dialog: AlertDialog = builder.create()
            dialog.show()
        }
    }

    @SuppressLint("MissingInflatedId")
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view:View = inflater.inflate(R.layout.fragmento_perfil_enc, container, false)
        txtCorreo = view.findViewById(R.id.txtEmailPE) as TextView
        txtPuntoVerde = view.findViewById(R.id.txtPuntoVerdePE) as TextView

        if (correo == "roberto_martinez09@gmail.com"){
            db.collection("Encargado").document(correo!!).get().addOnSuccessListener {
                db.collection("Punto Verde").document(it.get("cod_punto_verde") as String).get()
                    .addOnSuccessListener {
                        puntoVerde = it.get("titulo") as String
                        txtCorreo.text = correo
                        txtPuntoVerde.text = "Punto Verde: $puntoVerde"
                    }
            }
        }else if (esEmprendedor()){
            db.collection("Emprendedor").document(correo!!).get().addOnSuccessListener {
                txtCorreo.text = correo
                txtPuntoVerde.text = it.get("nombre_emprendimiento") as String
            }
        }


        return view
    }

    private fun esEmprendedor(): Boolean {
        var esEmprendedor:Boolean = false
        esEmprendedor = (correo == "eriiicarrillo@gmail.com" ||
                correo == "lautaro.agustin2699@gmail.com" ||
                correo == "luisvaldez@gmail.com" ||
                correo == "mateo.fran@gmail.com" ||
                correo == "soleemorenoo@gmail.com")
        return esEmprendedor
    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        cerrarSesion()
    }
}