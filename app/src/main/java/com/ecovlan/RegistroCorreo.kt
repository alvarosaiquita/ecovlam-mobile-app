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
import kotlinx.android.synthetic.main.activity_registro_correo.tietNombreUsuario as tietNombreUsuario

class RegistroCorreo : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportActionBar?.hide() //Quita la barra de acción
        this.getWindow().setBackgroundDrawableResource(R.drawable.color_degradado1) //Color degradado a la barra de estado
        setContentView(R.layout.activity_registro_correo)

        //Setup
        setup()
        tietFechaNacimiento.setOnClickListener {
            showDatePickerDialog()
        }

        cambioTexto() //Se ejecuta posterior a un error, al cambiar el texto erróneo, limpiándolo
    }

    private fun cambioTexto(){
        tietNombre.addTextChangedListener(object: TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun afterTextChanged(p0: Editable?) {
                txtinNombre.isErrorEnabled = false
            }
        })
        tietApellido.addTextChangedListener(object: TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun afterTextChanged(p0: Editable?) {
                txtinApellido.isErrorEnabled = false
            }
        })
        tietCorreo.addTextChangedListener(object: TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun afterTextChanged(p0: Editable?) {
                txtinCorreo.isErrorEnabled = false
            }
        })
        tietTelefono.addTextChangedListener(object: TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun afterTextChanged(p0: Editable?) {
                txtinTelefono.isErrorEnabled = false
            }
        })
        tietDNI.addTextChangedListener(object: TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun afterTextChanged(p0: Editable?) {
                txtinDNI.isErrorEnabled = false
            }
        })
        ddmGenero.addTextChangedListener(object: TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun afterTextChanged(p0: Editable?) {
                txtinGenero.isErrorEnabled = false
            }
        })
        tietFechaNacimiento.addTextChangedListener(object: TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun afterTextChanged(p0: Editable?) {
                txtinFachaNacimiento.isErrorEnabled = false
            }
        })
        tietCalle.addTextChangedListener(object: TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun afterTextChanged(p0: Editable?) {
                txtinCalle.isErrorEnabled = false
            }
        })
        tietNumero.addTextChangedListener(object: TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun afterTextChanged(p0: Editable?) {
                txtinNumero.isErrorEnabled = false
            }
        })
        tietBarrio.addTextChangedListener(object: TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun afterTextChanged(p0: Editable?) {
                txtinBarrio.isErrorEnabled = false
            }
        })
        ddmLocalidad.addTextChangedListener(object: TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun afterTextChanged(p0: Editable?) {
                txtinLocalidad.isErrorEnabled = false
            }
        })
        tietNombreUsuario.addTextChangedListener(object: TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun afterTextChanged(p0: Editable?) {
                txtinNombreUsuario.isErrorEnabled = false
            }
        })
        tietContraseñaRegistro.addTextChangedListener(object: TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun afterTextChanged(p0: Editable?) {
                txtinContraseñaRegistro.isErrorEnabled = false
            }
        })
        tietConfirmarContraseña.addTextChangedListener(object: TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun afterTextChanged(p0: Editable?) {
                txtinConfirmarContraseña.isErrorEnabled = false
            }
        })
    }

    private fun showDatePickerDialog(){
        val datePicker = DatePickerFragment { day, month, year -> onDateSelected(day, month, year) }
        datePicker.show(supportFragmentManager, "datePicker")
    }

    private fun onDateSelected(day: Int, month: Int, year: Int) {
        tietFechaNacimiento.setText("$day/"+(month+1).toString()+"/$year")
    }

    private fun setup() {
        btnRegistrarme.setOnClickListener {
            if (camposValidos()){
                FirebaseAuth.getInstance().createUserWithEmailAndPassword(tietCorreo.text.toString(),
                    tietContraseñaRegistro.text.toString()).addOnCompleteListener {
                        if (it.isSuccessful){
                            guardarNuevoUsuario()
                            showHome(it.result?.user?.email?:"",ProviderType.CORREO)
                        }else{
                            correoExistente()
                            //showAlert()
                        }
                }
            }else{
                //showAlert()
            }
        }

    }

    private fun correoExistente(){
        txtinCorreo.error = "La dirección de correo ingresada ya ha sido utilizada"
    }

    private fun guardarNuevoUsuario(){
        db.collection("Reciclador").document(tietCorreo.text.toString()).set(
            hashMapOf(
                "nombre" to tietNombre.text.toString(),
                "apellido" to tietApellido.text.toString(),
                "telefono" to tietTelefono.text.toString(),
                "dni" to tietDNI.text.toString(),
                "genero" to ddmGenero.text.toString(),
                "fecha_nacimiento" to tietFechaNacimiento.text.toString(),
                "calle" to tietCalle.text.toString(),
                "numero" to tietNumero.text.toString(),
                "barrio" to tietBarrio.text.toString(),
                "nombre_usuario" to tietNombreUsuario.text.toString(),
                "localidad" to ddmLocalidad.text.toString(),
                "puntos" to 100
            )
        )
    }

    private fun camposValidos():Boolean{
        val cv:Boolean = camposVacios()
        val vc:Boolean = validarCampos()
        return cv && vc
    }



    private fun correoValido(email: String) : Boolean  {
        val emailPattern = "[a-zA-Z0-9._-]+@[a-z]+[.+[a-z]+]+"
        if (email.matches(emailPattern.toRegex())) {
            return true
        } else {
            return false
        }
    }

    private fun validarCampos():Boolean{
        var camposValidos=true

        if (tietCorreo.text!!.isNotEmpty()){
            if (!correoValido(tietCorreo.text.toString())){
                txtinCorreo.error = "Ingrese una dirección de correo válida"
                camposValidos=false
            }
        }

        if (tietTelefono.text!!.isNotEmpty()){
            if (tietTelefono.text!!.length<10){
                txtinTelefono.error = "Ingrese un número télefonico válido"
                camposValidos=false
            }else if (tietTelefono.text!!.length>10){
                txtinTelefono.error = "Ingrese un número télefonico válido"
                camposValidos=false
            }
        }

        if (tietDNI.text!!.isNotEmpty()){
            if (tietDNI.text!!.length<7){
                txtinDNI.error = "Ingrese un número de DNI válido"
                camposValidos=false
            }else if (tietDNI.text!!.length>8){
                txtinDNI.error = "Ingrese un número de DNI válido"
                camposValidos=false
            }
        }


        if (tietNumero.text!!.length>10){
            txtinNumero.error = "Ingrese un número de dirección válido"
            camposValidos=false
        }

        //Validación de nombre de usuario
        if (tietNombreUsuario.text!!.isNotEmpty()){
            if (nombreUsuarioInvalido()){
                txtinNombreUsuario.error = "El nombre de usuario debe conformarse a partir de letras en minúsculas" +
                        ", números y/o los símbolos guión medio (-), guión bajo (_), punto (.)"
                camposValidos=false
            }
            if (tietNombreUsuario.text!!.length>16){
                txtinNombreUsuario.error = "El nombre de usuario no debe superar los 16 caracteres"
                camposValidos=false
            }else if (tietNombreUsuario.text!!.length<6){
                txtinNombreUsuario.error = "El nombre de usuario debe tener más de 5 caracteres"
                camposValidos=false
            }
        }

        //Validacion contraseña
        if (tietContraseñaRegistro.text!!.isNotEmpty()){
            if (contraseniaInvalida()){
                txtinContraseñaRegistro.error = "La contraseña debe conformarse a partir de letras en mayúsculas," +
                        " minúsculas y/o números"
                camposValidos=false
            }else if (tietContraseñaRegistro.text!!.length<6){
                txtinContraseñaRegistro.error = "La contraseña debe tener un mínimo de 6 caracteres y un máximo de 16"
                camposValidos=false
            }else if (tietContraseñaRegistro.text!!.length>16){
                txtinContraseñaRegistro.error = "La contraseña debe tener un mínimo de 6 caracteres y un máximo de 16"
                camposValidos=false
            } //Validacion confirmar contraseña
            else if (tietContraseñaRegistro.text!!.toString() != tietConfirmarContraseña.text!!.toString()){
                txtinContraseñaRegistro.error = "  "
                txtinConfirmarContraseña.error = "Las contraseñas no coinciden"
                camposValidos=false
            }
        }

        return camposValidos
    }

    private fun contraseniaInvalida():Boolean{
        for (c in tietContraseñaRegistro.text!!){
            if (c !in 'a'..'z' && c !in 'A'..'Z' && c !in '0'..'9'){
                return true
            }
        }
        return false
    }

    private fun nombreUsuarioInvalido():Boolean{
        for (c in tietNombreUsuario.text!!){
            if (c !in 'a'..'z' && c !in '0'..'9' && c != '-' && c != '_' && c != '.'){
                return true
            }
        }
        return false
    }

    private fun camposVacios():Boolean{
        var camposVacios:Boolean=true
        if (tietNombre.text!!.isEmpty()) {
            txtinNombre.error = "Ingrese su nombre o nombres"
            camposVacios=false
        }
        if (tietApellido.text!!.isEmpty()) {
            txtinApellido.error = "Ingrese su apellido o apellidos"
            camposVacios=false
        }
        if (tietCorreo.text!!.isEmpty()) {
            txtinCorreo.error = "Ingrese su correo electrónico"
            camposVacios=false
        }
        if (tietTelefono.text!!.isEmpty()) {
            txtinTelefono.error = "Ingrese su número de télefono"
            camposVacios=false
        }
        if (tietDNI.text!!.isEmpty()) {
            txtinDNI.error = "Ingrese su número de DNI"
            camposVacios=false
        }
        if (ddmGenero.text!!.isEmpty()) {
            txtinGenero.error = "Ingrese su género"
            camposVacios=false
        }
        if (tietFechaNacimiento.text!!.isEmpty()) {
            txtinFachaNacimiento.error = "Ingrese su fecha de nacimiento"
            camposVacios=false
        }
        if (tietCalle.text!!.isEmpty()) {
            txtinCalle.error = "Ingrese su calle"
            camposVacios=false
        }
        if (tietNumero.text!!.isEmpty()) {
            txtinNumero.error = "Ingrese su número de dirección"
            camposVacios=false
            //return camposVacios
        }
        if (tietBarrio.text!!.isEmpty()) {
            txtinBarrio.error = "Ingrese su barrio"
            camposVacios=false
        }
        if (ddmLocalidad.text!!.isEmpty()) {
            txtinLocalidad.error = "Ingrese la localidad donde vive"
            camposVacios=false
        }
        if (tietNombreUsuario.text!!.isEmpty()) {
            txtinNombreUsuario.error = "Ingrese un nombre de usuario"
            camposVacios=false
        }
        if (tietContraseñaRegistro.text!!.isEmpty()) {
            txtinContraseñaRegistro.error = "Ingrese una contraseña"
            camposVacios=false
        }
        if (tietConfirmarContraseña.text!!.isEmpty()) {
            txtinConfirmarContraseña.error = "Confirme su contraseña"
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

    private fun showHome (email:String, provider:ProviderType){
        val homeIntent:Intent = Intent(this,Principal::class.java).apply {
            //Pasar valores a otra actividad
            putExtra("email",email)
            putExtra("provider",provider.name)
        }
        startActivity(homeIntent)
        finish()
    }

}