package com.ecovlan

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import kotlinx.android.synthetic.main.activity_de_prueba.*

private const val CORREO_ENCARGADO = "correo"
private const val CORREO_RECICLADOR = "correo"
private const val PROVEEDOR_ENCARGADO = "proveedor"
private const val PROVEEDOR_RECICLADOR = "proveedor"

class DePrueba : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportActionBar?.hide() //Quita la barra de acción
        this.getWindow().setBackgroundDrawableResource(R.drawable.color_degradado1) //Color degradado a la barra de estado
        setContentView(R.layout.activity_de_prueba)

        //Atrapando los datos enviados desde Login
        val bundle: Bundle? = intent.extras
        val email: String? = bundle?.getString("email")
        val provider: String? = bundle?.getString("provider")

        //Setup
        setup(email,provider)

        tietFechaNacimientoGR.setOnClickListener {
            showDatePickerDialog()
        }

        cambioTexto() //Se ejecuta posterior a un error, al cambiar el texto erróneo, limpiándolo
    }

    private fun setup(email: String?,provider: String?) {
        btnComenzarGR.setOnClickListener {
            if (camposValidos()){
                guardarNuevoUsuario(email)
                showHome(email,provider)
            }else{
                //showAlert()
            }
        }
    }

    private fun showHome (email:String?, provider:String?){
        if (email == "roberto_martinez09@gmail.com"){
            val homeEncargadoIntent: Intent = Intent(this,PrincipalEnc::class.java).apply {
                putExtra(CORREO_ENCARGADO, email)
                putExtra(PROVEEDOR_ENCARGADO,provider)
            }
            startActivity(homeEncargadoIntent)
        }else{
            val homeIntent: Intent = Intent(this,Principal::class.java).apply {
                putExtra("email",email)
                putExtra("provider",provider)
            }
            startActivity(homeIntent)
        }
    }

    private fun guardarNuevoUsuario(email: String?){
        db.collection("Reciclador").document(email.toString()).set(
            hashMapOf(
                "nombre" to tietNombreGR.text.toString(),
                "apellido" to tietApellidoGR.text.toString(),
                "nombre_usuario" to tietNombreUsuarioGR.text.toString(),
                "telefono" to tietTelefonoGR.text.toString(),
                "dni" to tietDNIGR.text.toString(),
                "genero" to ddmGeneroGR.text.toString(),
                "fecha_nacimiento" to tietFechaNacimientoGR.text.toString(),
                "calle" to tietCalleGR.text.toString(),
                "numero" to tietNumeroGR.text.toString(),
                "barrio" to tietBarrioGR.text.toString(),
                "localidad" to ddmLocalidadGR.text.toString(),
                "puntos" to "100"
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

        if (tietTelefonoGR.text!!.isNotEmpty()){
            if (tietTelefonoGR.text!!.length<10){
                txtinTelefonoGR.error = "Ingrese un número télefonico válido"
                camposValidos=false
            }else if (tietTelefonoGR.text!!.length>10){
                txtinTelefonoGR.error = "Ingrese un número télefonico válido"
                camposValidos=false
            }
        }

        if (tietDNIGR.text!!.isNotEmpty()){
            if (tietDNIGR.text!!.length<7){
                txtinDNIGR.error = "Ingrese un número de DNI válido"
                camposValidos=false
            }else if (tietDNIGR.text!!.length>8){
                txtinDNIGR.error = "Ingrese un número de DNI válido"
                camposValidos=false
            }
        }

        if (tietNumeroGR.text!!.length>10){
            txtinNumeroGR.error = "Ingrese un número de dirección válido"
            camposValidos=false
        }

        //Validación de nombre de usuario
        if (tietNombreUsuarioGR.text!!.isNotEmpty()){
            if (nombreUsuarioInvalido()){
                txtinNombreUsuarioGR.error = "El nombre de usuario debe conformarse a partir de letras en minúsculas" +
                        ", números y/o los símbolos guión medio (-), guión bajo (_), punto (.)"
                camposValidos=false
            }
            if (tietNombreUsuarioGR.text!!.length>16){
                txtinNombreUsuarioGR.error = "El nombre de usuario no debe superar los 16 caracteres"
                camposValidos=false
            }else if (tietNombreUsuarioGR.text!!.length<6){
                txtinNombreUsuarioGR.error = "El nombre de usuario debe tener más de 5 caracteres"
                camposValidos=false
            }
        }

        return camposValidos
    }

    private fun nombreUsuarioInvalido():Boolean{
        for (c in tietNombreUsuarioGR.text!!){
            if (c !in 'a'..'z' && c !in '0'..'9' && c != '-' && c != '_' && c != '.'){
                return true
            }
        }
        return false
    }

    private fun camposVacios():Boolean{
        var camposVacios:Boolean=true
        if (tietNombreGR.text!!.isEmpty()) {
            txtinNombreGR.error = "Ingrese su nombre o nombres"
            camposVacios=false
        }
        if (tietApellidoGR.text!!.isEmpty()) {
            txtinApellidoGR.error = "Ingrese su apellido o apellidos"
            camposVacios=false
        }
        if (tietNombreUsuarioGR.text!!.isEmpty()) {
            txtinNombreUsuarioGR.error = "Ingrese un nombre de usuario"
            camposVacios=false
        }
        if (tietTelefonoGR.text!!.isEmpty()) {
            txtinTelefonoGR.error = "Ingrese su número de télefono"
            camposVacios=false
        }
        if (tietDNIGR.text!!.isEmpty()) {
            txtinDNIGR.error = "Ingrese su número de DNI"
            camposVacios=false
        }
        if (ddmGeneroGR.text!!.isEmpty()) {
            txtinGeneroGR.error = "Ingrese su género"
            camposVacios=false
        }
        if (tietFechaNacimientoGR.text!!.isEmpty()) {
            txtinFachaNacimientoGR.error = "Ingrese su fecha de nacimiento"
            camposVacios=false
        }
        if (tietCalleGR.text!!.isEmpty()) {
            txtinCalleGR.error = "Ingrese su calle"
            camposVacios=false
        }
        if (tietNumeroGR.text!!.isEmpty()) {
            txtinNumeroGR.error = "Ingrese su número de dirección"
            camposVacios=false
            //return camposVacios
        }
        if (tietBarrioGR.text!!.isEmpty()) {
            txtinBarrioGR.error = "Ingrese su barrio"
            camposVacios=false
        }
        if (ddmLocalidadGR.text!!.isEmpty()) {
            txtinLocalidadGR.error = "Ingrese la localidad donde vive"
            camposVacios=false
        }

        return camposVacios
    }

    private fun cambioTexto(){
        tietNombreGR.addTextChangedListener(object: TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun afterTextChanged(p0: Editable?) {
                txtinNombreGR.isErrorEnabled = false
            }
        })
        tietApellidoGR.addTextChangedListener(object: TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun afterTextChanged(p0: Editable?) {
                txtinApellidoGR.isErrorEnabled = false
            }
        })
        tietNombreUsuarioGR.addTextChangedListener(object: TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun afterTextChanged(p0: Editable?) {
                txtinNombreUsuarioGR.isErrorEnabled = false
            }
        })
        tietTelefonoGR.addTextChangedListener(object: TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun afterTextChanged(p0: Editable?) {
                txtinTelefonoGR.isErrorEnabled = false
            }
        })
        tietDNIGR.addTextChangedListener(object: TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun afterTextChanged(p0: Editable?) {
                txtinDNIGR.isErrorEnabled = false
            }
        })
        ddmGeneroGR.addTextChangedListener(object: TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun afterTextChanged(p0: Editable?) {
                txtinGeneroGR.isErrorEnabled = false
            }
        })
        tietFechaNacimientoGR.addTextChangedListener(object: TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun afterTextChanged(p0: Editable?) {
                txtinFachaNacimientoGR.isErrorEnabled = false
            }
        })
        tietCalleGR.addTextChangedListener(object: TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun afterTextChanged(p0: Editable?) {
                txtinCalleGR.isErrorEnabled = false
            }
        })
        tietNumeroGR.addTextChangedListener(object: TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun afterTextChanged(p0: Editable?) {
                txtinNumeroGR.isErrorEnabled = false
            }
        })
        tietBarrioGR.addTextChangedListener(object: TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun afterTextChanged(p0: Editable?) {
                txtinBarrioGR.isErrorEnabled = false
            }
        })
        ddmLocalidadGR.addTextChangedListener(object: TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun afterTextChanged(p0: Editable?) {
                txtinLocalidadGR.isErrorEnabled = false
            }
        })
    }


    private fun showDatePickerDialog(){
        val datePicker = DatePickerFragment { day, month, year -> onDateSelected(day, month, year) }
        datePicker.show(supportFragmentManager, "datePicker")
    }

    private fun onDateSelected(day: Int, month: Int, year: Int) {
        tietFechaNacimientoGR.setText("$day/"+(month+1).toString()+"/$year")
    }
}