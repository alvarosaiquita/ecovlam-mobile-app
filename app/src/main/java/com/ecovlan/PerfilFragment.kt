package com.ecovlan

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import com.google.firebase.auth.FirebaseAuth
import kotlinx.android.synthetic.main.fragment_perfil.*

private const val CORREO = "correo"
private const val PROVEEDOR = "proveedor"

class PerfilFragment : Fragment() {

    private var correo: String? = null
    private var proveedor: String? = null
    private lateinit var txtCorreo:TextView
    private lateinit var txtProveedor:TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            correo = it.getString(CORREO)
            proveedor = it.getString(PROVEEDOR)
        }

    }

    private fun cerrarSesion(){
        btnCerrarSesion.setOnClickListener {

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

            /*//Borrado de datos luego de cerrar sesion
            val prefs: SharedPreferences.Editor = this.requireActivity().getSharedPreferences(getString(R.string.prefs_file),
                Context.MODE_PRIVATE).edit()
            prefs.clear()
            prefs.apply()

            FirebaseAuth.getInstance().signOut()
            val loginIntent: Intent = Intent(this.context,Login::class.java)
            startActivity(loginIntent)
            requireActivity().finish()*/
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view:View = inflater.inflate(R.layout.fragment_perfil, container, false)
        txtCorreo = view.findViewById(R.id.txtEmail) as TextView
        txtProveedor = view.findViewById(R.id.txtProveedor) as TextView
        txtCorreo.text = correo
        txtProveedor.text = proveedor

        return view
    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        cerrarSesion()
    }

}