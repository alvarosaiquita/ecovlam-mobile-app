package com.ecovlan

import android.app.DatePickerDialog
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import com.google.android.material.textfield.TextInputLayout
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.android.synthetic.main.activity_login.*
import kotlinx.android.synthetic.main.activity_registro_correo.*
import kotlinx.android.synthetic.main.activity_registro_google.*

private const val PROVEEDOR = "proveedor"
private const val CORREO_ENCARGADO = "correo"

class RegistroGoogle : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportActionBar?.hide() //Quita la barra de acción
        this.getWindow().setBackgroundDrawableResource(R.drawable.color_degradado1) //Color degradado a la barra de estado
        setContentView(R.layout.activity_registro_google)

        //Atrapando los datos enviados desde Login
        val bundle: Bundle? = intent.extras
        val email: String? = bundle?.getString("email")
        val provider: String? = bundle?.getString("provider")

        //Setup
        /*setup(email,provider)

        tietFechaNacimientoG.setOnClickListener {
            showDatePickerDialog()
        }

        cambioTexto()*/ //Se ejecuta posterior a un error, al cambiar el texto erróneo, limpiándolo
    }

    private fun cambioTexto(){
        tietNombreG.addTextChangedListener(object: TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun afterTextChanged(p0: Editable?) {
                txtinNombreG.isErrorEnabled = false
            }
        })
        tietApellidoG.addTextChangedListener(object: TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun afterTextChanged(p0: Editable?) {
                txtinApellidoG.isErrorEnabled = false
            }
        })
        tietNombreUsuarioG.addTextChangedListener(object: TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun afterTextChanged(p0: Editable?) {
                txtinNombreUsuarioG.isErrorEnabled = false
            }
        })
        tietTelefonoG.addTextChangedListener(object: TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun afterTextChanged(p0: Editable?) {
                txtinTelefonoG.isErrorEnabled = false
            }
        })
        tietDNIG.addTextChangedListener(object: TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun afterTextChanged(p0: Editable?) {
                txtinDNIG.isErrorEnabled = false
            }
        })
        ddmGeneroG.addTextChangedListener(object: TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun afterTextChanged(p0: Editable?) {
                txtinGeneroG.isErrorEnabled = false
            }
        })
        tietFechaNacimientoG.addTextChangedListener(object: TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun afterTextChanged(p0: Editable?) {
                txtinFachaNacimientoG.isErrorEnabled = false
            }
        })
        tietCalleG.addTextChangedListener(object: TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun afterTextChanged(p0: Editable?) {
                txtinCalleG.isErrorEnabled = false
            }
        })
        tietNumeroG.addTextChangedListener(object: TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun afterTextChanged(p0: Editable?) {
                txtinNumeroG.isErrorEnabled = false
            }
        })
        tietBarrioG.addTextChangedListener(object: TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun afterTextChanged(p0: Editable?) {
                txtinBarrioG.isErrorEnabled = false
            }
        })
        ddmLocalidadG.addTextChangedListener(object: TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun afterTextChanged(p0: Editable?) {
                txtinLocalidadG.isErrorEnabled = false
            }
        })
    }

    private fun showDatePickerDialog(){
        val datePicker = DatePickerFragment { day, month, year -> onDateSelected(day, month, year) }
        datePicker.show(supportFragmentManager, "datePicker")
    }

    private fun onDateSelected(day: Int, month: Int, year: Int) {
        tietFechaNacimientoG.setText("$day/"+(month+1).toString()+"/$year")
    }

    private fun setup(email: String?,provider: String?) {
        btnComenzar.setOnClickListener {
            if (camposValidos()){
                guardarNuevoUsuario(email)
                showHome(email,provider)
            }else{
                //showAlert()
            }
        }
    }

    private fun guardarNuevoUsuario(email: String?){
        db.collection("Reciclador").document(email.toString()).set(
            hashMapOf(
                "nombre" to tietNombreG.text.toString(),
                "apellido" to tietApellidoG.text.toString(),
                "nombre_usuario" to tietNombreUsuarioG.text.toString(),
                "telefono" to tietTelefonoG.text.toString(),
                "dni" to tietDNIG.text.toString(),
                "genero" to ddmGeneroG.text.toString(),
                "fecha_nacimiento" to tietFechaNacimientoG.text.toString(),
                "calle" to tietCalleG.text.toString(),
                "numero" to tietNumeroG.text.toString(),
                "barrio" to tietBarrioG.text.toString(),
                "localidad" to ddmLocalidadG.text.toString(),
                "puntos" to 100
            )
        )
    }

    private fun camposValidos():Boolean{
        val cv:Boolean = camposVacios()
        val vc:Boolean = validarCampos()
        return cv && vc
    }

    private fun validarCampos():Boolean{
        var camposValidos=true

        if (tietTelefonoG.text!!.isNotEmpty()){
            if (tietTelefonoG.text!!.length<10){
                txtinTelefonoG.error = "Ingrese un número télefonico válido"
                camposValidos=false
            }else if (tietTelefonoG.text!!.length>10){
                txtinTelefonoG.error = "Ingrese un número télefonico válido"
                camposValidos=false
            }
        }

        if (tietDNIG.text!!.isNotEmpty()){
            if (tietDNIG.text!!.length<7){
                txtinDNIG.error = "Ingrese un número de DNI válido"
                camposValidos=false
            }else if (tietDNIG.text!!.length>8){
                txtinDNIG.error = "Ingrese un número de DNI válido"
                camposValidos=false
            }
        }


        if (tietNumeroG.text!!.length>10){
            txtinNumeroG.error = "Ingrese un número de dirección válido"
            camposValidos=false
        }

        //Validación de nombre de usuario
        if (tietNombreUsuarioG.text!!.isNotEmpty()){
            if (nombreUsuarioInvalido()){
                txtinNombreUsuarioG.error = "El nombre de usuario debe conformarse a partir de letras en minúsculas" +
                        ", números y/o los símbolos guión medio (-), guión bajo (_), punto (.)"
                camposValidos=false
            }
            if (tietNombreUsuarioG.text!!.length>16){
                txtinNombreUsuarioG.error = "El nombre de usuario no debe superar los 16 caracteres"
                camposValidos=false
            }else if (tietNombreUsuarioG.text!!.length<6){
                txtinNombreUsuarioG.error = "El nombre de usuario debe tener más de 5 caracteres"
                camposValidos=false
            }
        }

        return camposValidos
    }

    private fun nombreUsuarioInvalido():Boolean{
        for (c in tietNombreUsuarioG.text!!){
            if (c !in 'a'..'z' && c !in '0'..'9' && c != '-' && c != '_' && c != '.'){
                return true
            }
        }
        return false
    }

    private fun camposVacios():Boolean{
        var camposVacios:Boolean=true
        if (tietNombreG.text!!.isEmpty()) {
            txtinNombreG.error = "Ingrese su nombre o nombres"
            camposVacios=false
        }
        if (tietApellidoG.text!!.isEmpty()) {
            txtinApellidoG.error = "Ingrese su apellido o apellidos"
            camposVacios=false
        }
        if (tietNombreUsuarioG.text!!.isEmpty()) {
            txtinNombreUsuarioG.error = "Ingrese un nombre de usuario"
            camposVacios=false
        }
        if (tietTelefonoG.text!!.isEmpty()) {
            txtinTelefonoG.error = "Ingrese su número de télefono"
            camposVacios=false
        }
        if (tietDNIG.text!!.isEmpty()) {
            txtinDNIG.error = "Ingrese su número de DNI"
            camposVacios=false
        }
        if (ddmGeneroG.text!!.isEmpty()) {
            txtinGeneroG.error = "Ingrese su género"
            camposVacios=false
        }
        if (tietFechaNacimientoG.text!!.isEmpty()) {
            txtinFachaNacimientoG.error = "Ingrese su fecha de nacimiento"
            camposVacios=false
        }
        if (tietCalleG.text!!.isEmpty()) {
            txtinCalleG.error = "Ingrese su calle"
            camposVacios=false
        }
        if (tietNumeroG.text!!.isEmpty()) {
            txtinNumeroG.error = "Ingrese su número de dirección"
            camposVacios=false
            //return camposVacios
        }
        if (tietBarrioG.text!!.isEmpty()) {
            txtinBarrioG.error = "Ingrese su barrio"
            camposVacios=false
        }
        if (ddmLocalidadG.text!!.isEmpty()) {
            txtinLocalidadG.error = "Ingrese la localidad donde vive"
            camposVacios=false
        }

        return camposVacios
    }

    private fun showAlert(){
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Error")
        builder.setMessage("Error de autenticación de usuario")
        builder.setPositiveButton("Aceptar",null)
        val dialog:AlertDialog = builder.create()
        dialog.show()
    }

    private fun showHome (email:String?, provider:String?){
        if (email == "roberto_martinez09@gmail.com"){
            val homeEncargadoIntent:Intent = Intent(this,PrincipalEnc::class.java).apply {
                putExtra(CORREO_ENCARGADO, email)
                putExtra(PROVEEDOR,provider)
            }
            startActivity(homeEncargadoIntent)
        }else{
            val homeIntent:Intent = Intent(this,Principal::class.java).apply {
                putExtra("email",email)
                putExtra("provider",provider)
            }
            startActivity(homeIntent)
        }
    }

}