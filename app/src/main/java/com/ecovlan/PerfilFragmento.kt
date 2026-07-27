package com.ecovlan

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.google.firebase.auth.FirebaseAuth
import kotlinx.android.synthetic.main.activity_otorgar_puntos.*
import kotlinx.android.synthetic.main.fragmento_perfil.*
import kotlinx.android.synthetic.main.fragmento_perfil_enc.*

class PerfilFragmento : Fragment() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //REVISAR
        //Recibir valores de la actividad Principal
        arguments?.let {
            val email = it.getString("email")
            val provider = it.getString("provider")
            txtEmail.text = email
            txtProveedor.text = provider
        }
        /*val intent = Intent (requireContext(), Login::class.java)
        val recicladorEmail = intent.getStringExtra("email")
        val recicladorProvider = intent.getStringExtra("provider")*/
        //if (recicladorEmail != null){
            /*txtEmailPE.text = email
            txtProveedorPE.text = provider*/
        //}

        //Setup
        //setup(email?:"",provider?:"")
    }

    private fun setup(email:String, provider:String){
        txtEmail.text = email
        txtProveedor.text = provider
        btnCerrarSesion.setOnClickListener {
            FirebaseAuth.getInstance().signOut()
            val loginIntent:Intent = Intent(this.context,Login::class.java)
            startActivity(loginIntent)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragmento_perfil, container, false)
    }

    //Actividad a ejecutar cuando se inicia el fragmento
    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)

        if (arguments != null){
            val email = requireArguments().getString("email2")
            val provider = requireArguments().getString("provider2")
            /*val txtEmail = view?.findViewById<TextView>(R.id.txtEmailPE)
            val txtProveedor= view?.findViewById<TextView>(R.id.txtProveedorPE)*/
            txtEmail.text = email
            txtProveedor.text = provider
        }
        /*arguments?.let {
            val email = it.getString("email2")
            val provider = it.getString("provider2")
            txtEmailPE.text = email
            txtProveedorPE.text = provider
        }*/

        btnCerrarSesionPE.setOnClickListener {
            //FirebaseAuth.getInstance().signOut()
            val loginIntent:Intent = Intent(this.context,Login::class.java)
            startActivity(loginIntent)
        }
    }
}